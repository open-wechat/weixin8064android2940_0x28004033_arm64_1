package com.tencent.mm.ui;

import android.content.Intent;

/* loaded from: classes13.dex */
public class ld implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMNewPhotoEditUI f195922d;

    public ld(MMNewPhotoEditUI mMNewPhotoEditUI) {
        this.f195922d = mMNewPhotoEditUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNewPhotoEditUI", "connected!!!", null);
        int i16 = MMNewPhotoEditUI.f185326u;
        MMNewPhotoEditUI mMNewPhotoEditUI = this.f195922d;
        Intent intent = mMNewPhotoEditUI.getIntent();
        mMNewPhotoEditUI.f185328f = intent.getStringExtra("raw_photo_path");
        mMNewPhotoEditUI.f185329g = intent.getLongExtra("raw_photo_img_id", -1L);
        mMNewPhotoEditUI.f185330h = intent.getStringExtra("after_photo_edit");
        mMNewPhotoEditUI.f185333n = intent.getIntExtra("from_scene", 0);
        mMNewPhotoEditUI.f185334o = intent.getBooleanExtra("from_scene_small_preview", false);
        mMNewPhotoEditUI.f185332m = mMNewPhotoEditUI.f185336q.isAutoSave();
        mMNewPhotoEditUI.initView();
    }
}
