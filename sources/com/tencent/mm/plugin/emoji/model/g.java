package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class g implements dq.k0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f92159a;

    /* renamed from: b, reason: collision with root package name */
    public final int f92160b;

    public g(boolean z16) {
        LinkedList linkedList = new LinkedList();
        this.f92159a = linkedList;
        ArrayList<EmojiInfo> arrayListA = bq.t.g().a();
        this.f92160b = arrayListA.size();
        if (z16) {
            linkedList.add(new dq.z(0));
        }
        jq.z zVar = jq.k0.f281943q;
        int iA = zVar.b(false).a();
        int iG = zVar.b(false).g();
        m2.j("MicroMsg.EmojiCustomItem", "sync: " + iA + ", " + iG, null);
        int i16 = 0;
        for (EmojiInfo emojiInfo : arrayListA) {
            if (emojiInfo.field_catalog == 18) {
                this.f92160b--;
            } else {
                if (i16 >= iG) {
                    break;
                }
                if (i16 >= iA) {
                    ((LinkedList) this.f92159a).add(new dq.g(emojiInfo, 3, null, 0, 12, null));
                } else {
                    ((LinkedList) this.f92159a).add(new dq.g(emojiInfo, 0, null, 0, 12, null));
                }
                i16++;
            }
        }
        if (jq.k0.f281943q.b(false).e()) {
            ((LinkedList) this.f92159a).add(new dq.e0(0));
        }
    }

    @Override // dq.k0
    public dq.r P() {
        return dq.v0.b();
    }

    @Override // dq.k0
    public int a() {
        return this.f92160b;
    }

    @Override // dq.k0
    public List b() {
        return this.f92159a;
    }
}
