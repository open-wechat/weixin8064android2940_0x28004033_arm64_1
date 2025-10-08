package com.tencent.mm.ipcinvoker.extension;

import android.os.Parcel;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class c {

    /* renamed from: a */
    public static final Object f64345a = new byte[0];

    /* renamed from: b */
    public static final List f64346b = new LinkedList();

    /* renamed from: c */
    public static final Map f64347c = new HashMap();

    public static void a(a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (f64345a) {
            List list = f64346b;
            if (((LinkedList) list).contains(aVar)) {
                return;
            }
            ((HashMap) f64347c).put(aVar.getName(), aVar);
            ((LinkedList) list).add(aVar);
        }
    }

    public static a b(Object obj) {
        synchronized (f64345a) {
            for (a aVar : f64346b) {
                if (aVar.a(obj)) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public static Object c(String str, Parcel parcel) {
        a aVar;
        synchronized (f64345a) {
            aVar = (a) ((HashMap) f64347c).get(str);
        }
        if (aVar != null) {
            return aVar.b(parcel);
        }
        af0.c.c("Luggage.ObjectTypeTransfer", "Get transferClass '%s' return null", str);
        return null;
    }

    public static void d(Object obj, Parcel parcel) {
        a aVarB = b(obj);
        if (aVarB != null) {
            aVarB.c(obj, parcel);
        }
    }
}
