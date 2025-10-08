package com.tencent.kinda.framework.module.impl;

import com.tencent.kinda.gen.KindaWebService;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import rg0.j1;
import rj1.c1;
import sj1.b0;
import sj1.f0;

/* loaded from: classes2.dex */
public class KindaWebServiceImpl implements KindaWebService {
    private static final String TAG = "MicroMsg.KindaWebServiceImpl";

    @Override // com.tencent.kinda.gen.KindaWebService
    public void preLoad(String str) {
        m2.j(TAG, "preload Url:" + str, null);
        if (str.length() == 0) {
            return;
        }
        b0 b0Var = new b0();
        b0Var.f356750a = str;
        b0Var.f356752c = 175;
        ArrayList arrayList = new ArrayList();
        arrayList.add(b0Var);
        ((c1) ((f0) j1.s(f0.class))).h(arrayList);
    }
}
