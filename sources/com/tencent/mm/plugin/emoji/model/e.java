package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class e implements dq.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f92154a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public final int f92155b;

    public e() {
        ArrayList<EmojiInfo> arrayListB = bq.t.g().b(false);
        this.f92155b = arrayListB.size();
        jq.z zVar = jq.k0.f281943q;
        int iA = zVar.a(false).a();
        int iG = zVar.a(false).g();
        int i16 = 0;
        for (EmojiInfo emojiInfo : arrayListB) {
            if (i16 >= iG) {
                break;
            }
            if (i16 >= iA) {
                List list = this.f92154a;
                kotlin.jvm.internal.o.d(emojiInfo);
                list.add(new dq.g(emojiInfo, 3, null, 0, 12, null));
            } else {
                List list2 = this.f92154a;
                kotlin.jvm.internal.o.d(emojiInfo);
                list2.add(new dq.g(emojiInfo, 1, null, 0, 12, null));
            }
            i16++;
        }
        if (jq.k0.f281943q.a(false).e()) {
            this.f92154a.add(new dq.e0(1));
        }
    }

    @Override // dq.k0
    public dq.r P() {
        return dq.v0.a();
    }

    @Override // dq.k0
    public int a() {
        return this.f92155b;
    }

    @Override // dq.k0
    public List b() {
        return this.f92154a;
    }
}
