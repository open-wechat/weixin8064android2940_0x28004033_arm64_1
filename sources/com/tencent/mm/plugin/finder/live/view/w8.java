package com.tencent.mm.plugin.finder.live.view;

import android.app.Activity;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.eg4;
import wq4.jp1;
import wq4.qu1;

/* loaded from: classes3.dex */
public final class w8 {

    /* renamed from: d */
    public static final oh5.g f110358d = oh5.h.a(r8.f110260d);

    /* renamed from: a */
    public final q8 f110359a;

    /* renamed from: b */
    public final HashMap f110360b;

    /* renamed from: c */
    public final oh5.g f110361c;

    public w8(Activity activity, byte[] bArr) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110360b = new HashMap();
        this.f110361c = oh5.h.a(new v8(this));
        qu1 qu1Var = new qu1();
        if (bArr != null) {
            try {
                qu1Var.parseFrom(bArr);
                a(qu1Var);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveMultiTaskManager", "initMultiTaskData", th6);
            }
        }
        String string = qu1Var.getString(0);
        q8 q8Var = new q8(new s83.i(activity));
        this.f110359a = q8Var;
        if (string == null) {
            ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
            string = ((fk2.f3) bv4.n0.c(fk2.f3.class)).je();
        }
        q8Var.y(21, string);
    }

    public final void a(qu1 qu1Var) {
        String description;
        boolean zIsEmpty = qu1Var.getList(9).isEmpty();
        HashMap map = this.f110360b;
        if (zIsEmpty) {
            if (qu1Var.getLong(1) != 0) {
                map.put(Long.valueOf(qu1Var.getLong(1)), qu1Var);
                return;
            }
            return;
        }
        LinkedList<FinderObject> list = qu1Var.getList(9);
        kotlin.jvm.internal.o.f(list, "getAllHistoryFinderObjectList(...)");
        for (FinderObject finderObject : list) {
            jp1 liveInfo = finderObject.getLiveInfo();
            if (liveInfo != null) {
                Long lValueOf = Long.valueOf(liveInfo.getLong(0));
                qu1 qu1Var2 = new qu1();
                qu1Var2.set(0, ah0.v.t(liveInfo.getLong(0)));
                qu1Var2.set(1, Long.valueOf(liveInfo.getLong(0)));
                qu1Var2.set(2, finderObject.getObjectNonceId());
                qu1Var2.set(3, Long.valueOf(finderObject.getId()));
                String username = finderObject.getUsername();
                String str = "";
                if (username == null) {
                    username = "";
                }
                qu1Var2.set(4, username);
                FinderObjectDesc objectDesc = finderObject.getObjectDesc();
                if (objectDesc != null && (description = objectDesc.getDescription()) != null) {
                    str = description;
                }
                qu1Var2.set(5, str);
                qu1Var2.set(6, finderObject.getSessionBuffer());
                qu1Var2.set(7, finderObject);
                map.put(lValueOf, qu1Var2);
            }
        }
    }

    public final void b() {
        MultiTaskInfo multiTaskInfo;
        String headUrl;
        tb2.e eVar = tb2.e.f363001m;
        if (eVar != null) {
            zd2.v0 v0Var = (zd2.v0) eVar.a(zd2.v0.class);
            qu1 qu1Var = (qu1) this.f110360b.get(Long.valueOf(((zd2.x0) v0Var.business(zd2.x0.class)).f444317q.getLong(0)));
            if (qu1Var == null || (multiTaskInfo = this.f110359a.f13397a) == null) {
                return;
            }
            FinderObject finderObject = v0Var.f444180m;
            FinderContact contact = finderObject != null ? finderObject.getContact() : null;
            String strT = ah0.v.t(((zd2.x0) v0Var.business(zd2.x0.class)).f444317q.getLong(0));
            multiTaskInfo.field_id = strT;
            qu1Var.set(0, strT);
            eg4 eg4VarE0 = multiTaskInfo.E0();
            if (contact == null || (headUrl = contact.getHeadUrl()) == null) {
                headUrl = "";
            }
            eg4VarE0.set(5, headUrl);
            multiTaskInfo.field_data = qu1Var.toByteArray();
            if (contact != null) {
                multiTaskInfo.E0().set(0, contact.getNickname());
                FinderAuthInfo authInfo = contact.getAuthInfo();
                if (authInfo != null) {
                    FinderAuthInfo finderAuthInfo = authInfo.getAuthIconType() > 0 ? authInfo : null;
                    if (finderAuthInfo != null) {
                        multiTaskInfo.E0().set(6, Integer.valueOf(finderAuthInfo.getAuthIconType()));
                        multiTaskInfo.E0().set(2, finderAuthInfo.getAuthIconUrl());
                    }
                }
            }
        }
    }

    public w8(Activity activity, w8 manager) {
        qu1 qu1Var;
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(manager, "manager");
        this.f110360b = new HashMap();
        this.f110361c = oh5.h.a(new v8(this));
        HashMap map = manager.f110360b;
        this.f110360b = map;
        q8 q8Var = new q8(new s83.i(activity));
        this.f110359a = q8Var;
        tb2.e eVar = tb2.e.f363001m;
        String string = (eVar == null || (qu1Var = (qu1) map.get(Long.valueOf(((zd2.x0) ((zd2.v0) eVar.a(zd2.v0.class)).business(zd2.x0.class)).f444317q.getLong(0)))) == null) ? null : qu1Var.getString(0);
        if (string == null) {
            ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
            string = ((fk2.f3) bv4.n0.c(fk2.f3.class)).je();
        }
        q8Var.y(21, string);
    }
}
