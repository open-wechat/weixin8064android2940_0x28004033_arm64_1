package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class ta {

    /* renamed from: a */
    public ua f27174a;

    public ua a() {
        ua uaVar = this.f27174a;
        List list = uaVar.f27202a;
        if (list == null) {
            uaVar.f27202a = Collections.emptyList();
        } else {
            uaVar.f27202a = Collections.unmodifiableList(list);
        }
        ua uaVar2 = this.f27174a;
        List list2 = uaVar2.f27203b;
        if (list2 == null) {
            uaVar2.f27203b = Collections.emptyList();
        } else {
            uaVar2.f27203b = Collections.unmodifiableList(list2);
        }
        ua uaVar3 = this.f27174a;
        List list3 = uaVar3.f27204c;
        if (list3 == null) {
            uaVar3.f27204c = Collections.emptyList();
        } else {
            uaVar3.f27204c = Collections.unmodifiableList(list3);
        }
        ua uaVar4 = this.f27174a;
        List list4 = uaVar4.f27205d;
        if (list4 == null) {
            uaVar4.f27205d = Collections.emptyList();
        } else {
            uaVar4.f27205d = Collections.unmodifiableList(list4);
        }
        ua uaVar5 = this.f27174a;
        List list5 = uaVar5.f27206e;
        if (list5 == null) {
            uaVar5.f27206e = Collections.emptyList();
        } else {
            uaVar5.f27206e = Collections.unmodifiableList(list5);
        }
        ua uaVar6 = this.f27174a;
        this.f27174a = null;
        return uaVar6;
    }

    public ta b(ua uaVar) {
        if (!uaVar.f27202a.isEmpty()) {
            ua uaVar2 = this.f27174a;
            if (uaVar2.f27202a == null) {
                uaVar2.f27202a = new ArrayList();
            }
            this.f27174a.f27202a.addAll(uaVar.f27202a);
        }
        if (!uaVar.f27203b.isEmpty()) {
            ua uaVar3 = this.f27174a;
            if (uaVar3.f27203b == null) {
                uaVar3.f27203b = new ArrayList();
            }
            this.f27174a.f27203b.addAll(uaVar.f27203b);
        }
        if (!uaVar.f27204c.isEmpty()) {
            ua uaVar4 = this.f27174a;
            if (uaVar4.f27204c == null) {
                uaVar4.f27204c = new ArrayList();
            }
            this.f27174a.f27204c.addAll(uaVar.f27204c);
        }
        if (!uaVar.f27205d.isEmpty()) {
            ua uaVar5 = this.f27174a;
            if (uaVar5.f27205d == null) {
                uaVar5.f27205d = new ArrayList();
            }
            this.f27174a.f27205d.addAll(uaVar.f27205d);
        }
        if (!uaVar.f27206e.isEmpty()) {
            ua uaVar6 = this.f27174a;
            if (uaVar6.f27206e == null) {
                uaVar6.f27206e = new ArrayList();
            }
            this.f27174a.f27206e.addAll(uaVar.f27206e);
        }
        return this;
    }
}
