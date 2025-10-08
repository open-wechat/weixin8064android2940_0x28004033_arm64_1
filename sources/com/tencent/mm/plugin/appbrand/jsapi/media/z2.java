package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Intent;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class z2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a3 f77317d;

    public z2(a3 a3Var) {
        this.f77317d = a3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        a3 a3Var = this.f77317d;
        intent.putExtra("key_send_raw_image", !a3Var.f76866e.f76883d.f76799h);
        intent.putExtra("key_force_show_raw_image_button", a3Var.f76866e.f76883d.f76800i);
        JsApiChooseImage$ChooseRequest jsApiChooseImage$ChooseRequest = a3Var.f76866e.f76883d;
        intent.putExtra("key_is_raw_image_button_disable", jsApiChooseImage$ChooseRequest.f76800i && !jsApiChooseImage$ChooseRequest.f76799h);
        intent.putExtra("max_select_count", a3Var.f76866e.f76883d.f76796e);
        intent.putExtra("query_source_type", a3Var.f76866e.f76886g);
        intent.putExtra("isPreviewPhoto", true);
        intent.putExtra("max_select_count", 1);
        ArrayList<String> arrayList = new ArrayList<>(1);
        arrayList.add(a3Var.f76865d);
        intent.putStringArrayListExtra("preview_image_list", arrayList);
        intent.putExtra("preview_image", true);
        intent.putExtra("key_force_hide_edit_image_button", true);
        intent.addFlags(67108864);
        a3Var.f76866e.startActivityForResult("gallery", ".ui.GalleryEntryUI", intent, 3);
    }
}
