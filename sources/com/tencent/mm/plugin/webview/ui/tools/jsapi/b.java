package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f174869d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f174870e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f174871f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f174872g;

    public b(y0 y0Var, int i16, boolean z16, ArrayList arrayList) {
        this.f174869d = y0Var;
        this.f174870e = i16;
        this.f174871f = z16;
        this.f174872g = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, NumberFormatException, UnsupportedEncodingException {
        Intent intent = new Intent();
        intent.putExtra("key_pick_local_pic_source_type", FFmpegMetadataRetriever.METADATA_KEY_ALBUM);
        boolean z16 = this.f174871f;
        ArrayList arrayList = this.f174872g;
        intent.putExtra("key_pick_local_media_local_ids", z16 ? com.tencent.mm.plugin.webview.model.j5.g(arrayList) : com.tencent.mm.plugin.webview.model.j5.h(arrayList));
        this.f174869d.mmOnActivityResult(this.f174870e, -1, intent);
    }
}
