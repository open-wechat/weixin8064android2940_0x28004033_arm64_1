package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.sdk.platformtools.d4;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class x0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f93557d;

    public x0(z0 z0Var) {
        this.f93557d = z0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        z0 z0Var = this.f93557d;
        int size = ((LinkedList) z0Var.f93591w).size();
        for (int i16 = 0; i16 < size; i16++) {
            if (((zv1.b) ((LinkedList) z0Var.f93591w).get(i16)).H.contains("internet_to_device") && ((zv1.b) ((LinkedList) z0Var.f93591w).get(i16)).H.contains("wechat_to_device")) {
                if (!((ArrayList) z0Var.f93592x).contains(((LinkedList) z0Var.f93591w).get(i16))) {
                    ((ArrayList) z0Var.f93592x).add((zv1.b) ((LinkedList) z0Var.f93591w).get(i16));
                    z0.a(z0Var, z0Var.f93592x);
                }
            }
        }
        return true;
    }
}
