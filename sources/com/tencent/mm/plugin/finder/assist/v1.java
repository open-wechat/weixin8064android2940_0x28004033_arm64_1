package com.tencent.mm.plugin.finder.assist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import wq4.ft0;
import wq4.n04;

/* loaded from: classes8.dex */
public final class v1 {

    /* renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f97119b = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public u1 f97120a;

    public final void a(XmlPullParser xmlPullParser, StringBuilder sb6, ArrayList arrayList) {
        String name = xmlPullParser.getName();
        u1 u1Var = this.f97120a;
        if (u1Var == null || u1Var.f97094b == null) {
            return;
        }
        String str = u1Var.f97093a;
        if (!kotlin.jvm.internal.o.b(name, str)) {
            sb6.append(u1Var.f97094b);
        } else if (kotlin.jvm.internal.o.b(str, "_finder_keyword_")) {
            ft0 ft0Var = u1Var.f97095c;
            String str2 = u1Var.f97094b;
            if (ft0Var != null && str2 != null) {
                if (str2.length() > 0) {
                    n04 n04Var = new n04();
                    n04Var.set(0, Integer.valueOf(sb6.length()));
                    n04Var.set(1, Integer.valueOf(str2.length()));
                    n04Var.set(2, ft0Var);
                    sb6.append(u1Var.f97094b);
                    sb6.append("#");
                    arrayList.add(n04Var);
                }
            }
        }
        this.f97120a = null;
    }

    public final void b(XmlPullParser xmlPullParser, StringBuilder sb6) {
        String name = xmlPullParser.getName();
        u1 u1Var = this.f97120a;
        if (name == null || name.length() == 0) {
            return;
        }
        if ((u1Var != null ? u1Var.f97094b : null) != null) {
            sb6.append(u1Var.f97094b);
            this.f97120a = null;
        }
        if (!kotlin.jvm.internal.o.b(name, "_finder_keyword_")) {
            this.f97120a = null;
            return;
        }
        int attributeCount = xmlPullParser.getAttributeCount();
        Long lValueOf = null;
        for (int i16 = 0; i16 < attributeCount; i16++) {
            if (kotlin.jvm.internal.o.b(xmlPullParser.getAttributeName(i16), "keyword_id")) {
                String attributeValue = xmlPullParser.getAttributeValue(i16);
                try {
                    kotlin.jvm.internal.o.d(attributeValue);
                    lValueOf = Long.valueOf(Long.parseLong(attributeValue));
                } catch (NumberFormatException unused) {
                    com.tencent.mm.sdk.platformtools.m2.e("FinderCommentSearchParser", "NumberFormatException: input = " + attributeValue, null);
                }
            }
        }
        if (lValueOf != null) {
            this.f97120a = new t1("_finder_keyword_", null, lValueOf.longValue());
        }
    }

    public final void c(XmlPullParser xmlPullParser, StringBuilder sb6, LinkedList linkedList) {
        Object next;
        String text = xmlPullParser.getText();
        u1 u1Var = this.f97120a;
        if (u1Var == null) {
            sb6.append(text);
            return;
        }
        if (!kotlin.jvm.internal.o.b(u1Var.f97093a, "_finder_keyword_")) {
            sb6.append(text);
            this.f97120a = null;
            return;
        }
        t1 t1Var = (t1) u1Var;
        kotlin.jvm.internal.o.d(text);
        Iterator it = linkedList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ft0 ft0Var = (ft0) next;
            boolean z16 = false;
            if (ft0Var.getLong(0) == t1Var.f97070d && kotlin.jvm.internal.o.b(ft0Var.getString(1), text)) {
                z16 = true;
            }
            if (z16) {
                break;
            }
        }
        ft0 ft0Var2 = (ft0) next;
        if (ft0Var2 != null) {
            t1Var.f97094b = text;
            t1Var.f97095c = ft0Var2;
        } else {
            sb6.append(text);
            this.f97120a = null;
        }
    }
}
