package com.tencent.mm.plugin.voip.ui;

import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import org.json.JSONArray;
import rg0.j1;

/* loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f166930d = new n0();

    public n0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = new ArrayList();
        try {
            ys4.c.d(new JSONArray(j1.u().d().v(y2.USERINFO_VOIP_QOS_CUSTOM_STRING, "")), new m0(arrayList));
        } catch (Exception unused) {
        }
        return arrayList;
    }
}
