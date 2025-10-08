package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.api.IEmojiInfo;
import java.util.LinkedList;
import wq4.b30;
import wq4.e30;
import wq4.z20;

/* loaded from: classes2.dex */
public final class j7 {

    /* renamed from: a, reason: collision with root package name */
    public IEmojiInfo f124423a;

    /* renamed from: b, reason: collision with root package name */
    public String f124424b;

    /* renamed from: c, reason: collision with root package name */
    public int f124425c;

    public j7(IEmojiInfo iEmojiInfo, String str, int i16) {
        this.f124423a = iEmojiInfo;
        this.f124424b = str;
        this.f124425c = i16;
    }

    public final z20 a() {
        int i16 = this.f124425c;
        if (i16 != 1) {
            if (i16 != 2 || this.f124424b == null) {
                return null;
            }
            z20 z20Var = new z20();
            LinkedList list = z20Var.getList(1);
            e30 e30Var = new e30();
            e30Var.set(0, this.f124424b);
            list.add(e30Var);
            return z20Var;
        }
        IEmojiInfo iEmojiInfo = this.f124423a;
        if (iEmojiInfo == null) {
            return null;
        }
        z20 z20Var2 = new z20();
        LinkedList list2 = z20Var2.getList(0);
        b30 b30Var = new b30();
        b30Var.set(0, iEmojiInfo.getMd5());
        b30Var.set(2, iEmojiInfo.j1());
        b30Var.set(4, iEmojiInfo.Q());
        b30Var.set(1, iEmojiInfo.E1());
        b30Var.set(5, ((com.tencent.mm.feature.emoji.l2) ((com.tencent.mm.feature.emoji.api.n6) bv4.n0.c(com.tencent.mm.feature.emoji.api.n6.class))).da(iEmojiInfo));
        b30Var.set(3, iEmojiInfo.getGroupId());
        b30Var.set(6, Integer.valueOf(iEmojiInfo.getHeight()));
        b30Var.set(7, Integer.valueOf(iEmojiInfo.getWidth()));
        list2.add(b30Var);
        return z20Var2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7)) {
            return false;
        }
        j7 j7Var = (j7) obj;
        return kotlin.jvm.internal.o.b(this.f124423a, j7Var.f124423a) && kotlin.jvm.internal.o.b(this.f124424b, j7Var.f124424b) && this.f124425c == j7Var.f124425c;
    }

    public int hashCode() {
        IEmojiInfo iEmojiInfo = this.f124423a;
        int iHashCode = (iEmojiInfo == null ? 0 : iEmojiInfo.hashCode()) * 31;
        String str = this.f124424b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Integer.hashCode(this.f124425c);
    }

    public String toString() {
        return "FinderCommentPostContent(emoji=" + this.f124423a + ", image=" + this.f124424b + ", contentType=" + this.f124425c + ')';
    }

    public /* synthetic */ j7(IEmojiInfo iEmojiInfo, String str, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? null : iEmojiInfo, (i17 & 2) != 0 ? null : str, (i17 & 4) != 0 ? 0 : i16);
    }
}
