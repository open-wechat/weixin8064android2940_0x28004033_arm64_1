package com.tencent.mm.plugin.downloader_app.model;

import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public abstract class r0 {

    /* renamed from: a */
    public static final LinkedList f91957a = new LinkedList();

    /* renamed from: b */
    public static final LinkedList f91958b = new LinkedList();

    /* renamed from: c */
    public static volatile boolean f91959c = false;

    public static void a(String str) {
        d();
        if (b(str)) {
            return;
        }
        f91957a.addFirst(str);
        if (xs1.b.b() == null) {
            return;
        }
        xs1.a aVar = new xs1.a();
        aVar.field_appId = str;
        aVar.field_modifyTime = System.currentTimeMillis();
        xs1.b.b().insert(aVar);
    }

    public static boolean b(String str) {
        d();
        return f91958b.contains(str) || f91957a.contains(str);
    }

    public static LinkedList c() {
        d();
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(f91957a);
        linkedList.addAll(f91958b);
        return linkedList;
    }

    public static void d() {
        if (f91959c) {
            return;
        }
        synchronized (r0.class) {
            if (f91959c) {
                return;
            }
            LinkedList linkedListA = xs1.b.a();
            if (linkedListA != null) {
                Iterator it = linkedListA.iterator();
                while (it.hasNext()) {
                    xs1.a aVar = (xs1.a) it.next();
                    String str = aVar.field_appId;
                    if (aVar.field_status == 1) {
                        LinkedList linkedList = f91958b;
                        if (!linkedList.contains(aVar.field_appId)) {
                            linkedList.add(aVar.field_appId);
                        }
                    } else {
                        LinkedList linkedList2 = f91957a;
                        if (!linkedList2.contains(aVar.field_appId)) {
                            linkedList2.add(aVar.field_appId);
                        }
                    }
                }
            }
            f91959c = true;
        }
    }

    public static void e(String str) {
        d();
        f91958b.remove(str);
        f91957a.remove(str);
        if (xs1.b.b() == null) {
            return;
        }
        xs1.c cVarB = xs1.b.b();
        cVarB.getClass();
        cVarB.execSQL("DownloadTaskItem", String.format("delete from %s where %s=\"%s\"", "DownloadTaskItem", "appId", str));
    }
}
