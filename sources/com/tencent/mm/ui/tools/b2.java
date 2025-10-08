package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.content.SharedPreferences;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropImageNewUI f197039d;

    public b2(CropImageNewUI cropImageNewUI) {
        this.f197039d = cropImageNewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        CropImageNewUI cropImageNewUI = this.f197039d;
        if (cropImageNewUI.f196778g == null) {
            return;
        }
        if (cropImageNewUI.getIntent().getBooleanExtra("CropImage_DirectlyIntoFilter", false)) {
            SharedPreferences.Editor editorEdit = cropImageNewUI.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).edit();
            editorEdit.putBoolean("CropImage_Filter_Show", cropImageNewUI.f196778g.findViewById(R.id.f40619cn3).getVisibility() == 0);
            editorEdit.commit();
        }
        String stringExtra = cropImageNewUI.getIntent().getStringExtra("CropImage_OutputPath");
        if (stringExtra == null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(vj0.b.m());
            sb6.append(rj.k.g((cropImageNewUI.f196784p + System.currentTimeMillis()).getBytes()));
            sb6.append("_fiter.jpg");
            stringExtra = sb6.toString();
        }
        Intent intent = new Intent();
        intent.putExtra("CropImage_Compress_Img", true);
        FilterImageView filterImageView = cropImageNewUI.f196778g;
        if (filterImageView != null) {
            intent.putExtra("CropImage_filterId", filterImageView.getFilterId());
        }
        if (cropImageNewUI.f196778g.getFilterId() == 0) {
            intent.putExtra("CropImage_OutputPath", cropImageNewUI.f196784p);
            cropImageNewUI.setResult(-1, intent);
        } else if (cropImageNewUI.P6(cropImageNewUI.f196778g.getFilterBmp(), stringExtra, false)) {
            intent.putExtra("CropImage_OutputPath", stringExtra);
            cropImageNewUI.setResult(-1, intent);
        } else {
            cropImageNewUI.setResult(-1);
        }
        cropImageNewUI.finish();
    }
}
