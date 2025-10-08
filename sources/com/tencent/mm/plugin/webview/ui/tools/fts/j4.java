package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class j4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174446d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f174447e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f174448f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f174449g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f174450h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f174451i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MMFTSSearchTabWebViewUI f174452m;

    public j4(MMFTSSearchTabWebViewUI mMFTSSearchTabWebViewUI, String str, Map map, int i16, String str2, String str3, String str4) {
        this.f174452m = mMFTSSearchTabWebViewUI;
        this.f174446d = str;
        this.f174447e = map;
        this.f174448f = i16;
        this.f174449g = str2;
        this.f174450h = str3;
        this.f174451i = str4;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, UnsupportedEncodingException {
        String strEncode;
        MMFTSSearchTabWebViewUI mMFTSSearchTabWebViewUI = this.f174452m;
        FTSEditTextView ftsEditText = mMFTSSearchTabWebViewUI.f174232o4.getFtsEditText();
        LinkedList linkedList = new LinkedList();
        String str = this.f174446d;
        ftsEditText.n(str, linkedList);
        mMFTSSearchTabWebViewUI.f174232o4.getFtsEditText().d();
        if (mMFTSSearchTabWebViewUI.f173805x != null) {
            mMFTSSearchTabWebViewUI.hideVKB();
            mMFTSSearchTabWebViewUI.f173805x.e(-2);
        }
        HashMap map = new HashMap();
        try {
            strEncode = URLEncoder.encode(new JSONObject(this.f174447e).toString(), rv.f32703b);
        } catch (UnsupportedEncodingException unused) {
            strEncode = "";
        }
        map.put("parentSearchID", String.format("%d:%s:%s:%s:%s", Integer.valueOf(this.f174448f), this.f174449g, str, this.f174450h, strEncode));
        String str2 = this.f174451i;
        if (!TextUtils.isEmpty(str2)) {
            map.put("mixerCommonContext", str2);
        }
        gj4.m mVar = mMFTSSearchTabWebViewUI.f173806x0;
        String str3 = this.f174446d;
        mVar.b0(str3, str3, new JSONArray(), 0, map);
    }
}
