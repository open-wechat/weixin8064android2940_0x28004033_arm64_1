package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.chatroom.storage.GroupToolItem;
import java.util.Comparator;

/* loaded from: classes7.dex */
public class ua implements Comparator {
    public ua(wa waVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((GroupToolItem) obj2).f60758f, ((GroupToolItem) obj).f60758f);
    }
}
