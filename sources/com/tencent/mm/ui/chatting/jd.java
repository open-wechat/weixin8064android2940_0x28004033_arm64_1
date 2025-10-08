package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public abstract class jd {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedList f189660a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedList f189661b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedList f189662c = new LinkedList();

    public static View a(int i16) {
        LinkedList linkedList = i16 == 1 ? f189660a : i16 == 2 ? f189661b : f189662c;
        if (linkedList.size() != 0) {
            return (View) linkedList.removeFirst();
        }
        return null;
    }

    public static void b(View view, int i16) {
        LinkedList linkedList = i16 == 1 ? f189660a : i16 == 2 ? f189661b : f189662c;
        if (linkedList.size() >= 35) {
            linkedList.removeFirst();
        }
        linkedList.addLast(view);
    }
}
