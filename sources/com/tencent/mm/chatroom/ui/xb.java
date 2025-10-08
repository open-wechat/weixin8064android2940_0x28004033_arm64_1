package com.tencent.mm.chatroom.ui;

import java.util.Comparator;

/* loaded from: classes12.dex */
public class xb implements Comparator {
    public xb(bc bcVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i16 = ((km.a) obj).f291344b;
        int i17 = ((km.a) obj2).f291344b;
        if (i16 > i17) {
            return 1;
        }
        return i16 == i17 ? 0 : -1;
    }
}
