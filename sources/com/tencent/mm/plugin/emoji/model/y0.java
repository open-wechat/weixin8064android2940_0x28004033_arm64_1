package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import com.tencent.mm.storage.r4;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class y0 {

    /* renamed from: a */
    public static final Set f92234a;

    /* renamed from: b */
    public static final Set f92235b;

    /* renamed from: c */
    public static final Set f92236c;

    static {
        Set setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        kotlin.jvm.internal.o.f(setSynchronizedSet, "synchronizedSet(...)");
        f92234a = setSynchronizedSet;
        Set setSynchronizedSet2 = Collections.synchronizedSet(new HashSet());
        kotlin.jvm.internal.o.f(setSynchronizedSet2, "synchronizedSet(...)");
        f92235b = setSynchronizedSet2;
        Set setSynchronizedSet3 = Collections.synchronizedSet(new HashSet());
        kotlin.jvm.internal.o.f(setSynchronizedSet3, "synchronizedSet(...)");
        f92236c = setSynchronizedSet3;
    }

    public static final void a() {
        Set set = f92235b;
        kotlin.jvm.internal.o.d(set);
        if (set.isEmpty()) {
            m2.j("MicroMsg.emoji.WearEmojiLogic", "no emoji need download", null);
            return;
        }
        Set set2 = f92236c;
        kotlin.jvm.internal.o.d(set2);
        if (!set2.isEmpty()) {
            m2.j("MicroMsg.emoji.WearEmojiLogic", "downloading emoji %s", set2.toString());
            return;
        }
        kotlin.jvm.internal.o.d(set);
        Iterator it = set.iterator();
        if (it != null) {
            String str = (String) it.next();
            kotlin.jvm.internal.o.d(set);
            set.remove(str);
            ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            EmojiGroupInfo emojiGroupInfoR1 = r4.f().b().r1(str, true);
            if (emojiGroupInfoR1 != null && (emojiGroupInfoR1.field_flag & 256) > 0) {
                m2.j("MicroMsg.emoji.WearEmojiLogic", "emoji already exist %s", str);
                a();
                return;
            }
            m2.j("MicroMsg.emoji.WearEmojiLogic", "start to download emoji %s", str);
            kotlin.jvm.internal.o.d(set2);
            set2.add(str);
            j1.n().f345592b.g(new du1.l(str, null, "", null, null, null, 0, 0, 0, null));
        }
    }
}
