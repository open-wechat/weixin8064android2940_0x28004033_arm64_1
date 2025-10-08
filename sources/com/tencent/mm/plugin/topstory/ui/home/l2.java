package com.tencent.mm.plugin.topstory.ui.home;

import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONArray;

/* loaded from: classes8.dex */
public class l2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f165053d;

    /* renamed from: e */
    public final /* synthetic */ String f165054e;

    /* renamed from: f */
    public final /* synthetic */ m2 f165055f;

    public l2(m2 m2Var, int i16, String str) {
        this.f165055f = m2Var;
        this.f165053d = i16;
        this.f165054e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f165054e;
        m2 m2Var = this.f165055f;
        int i16 = this.f165053d;
        try {
            String str2 = (String) m2Var.f165066g.get(Integer.valueOf(i16));
            JSONArray jSONArray = x8.K0(str2) ? new JSONArray() : new JSONArray(str2);
            jSONArray.put(str);
            m2Var.d(i16, jSONArray.toString());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryWebViewMgr", "addNegDocId finish: %s, %s", Integer.valueOf(i16), str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TopStory.TopStoryWebViewMgr", "addNegDocId, exception: " + e16.getMessage(), null);
        }
    }
}
