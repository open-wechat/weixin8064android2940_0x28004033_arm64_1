package com.tencent.mm.plugin.textstatus.ui;

import android.widget.ImageView;
import com.tencent.mm.ui.widget.MMEditText;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class v5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f164394e;

    public v5(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2, String str) {
        this.f164393d = textStatusDoWhatActivityV2;
        this.f164394e = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164393d;
        textStatusDoWhatActivityV2.U6().f309176h.f226111d.add(this.f164394e);
        ImageView imageView = textStatusDoWhatActivityV2.G;
        if (imageView != null) {
            imageView.setImageDrawable(null);
        }
        p64.f.U(textStatusDoWhatActivityV2.T6(), textStatusDoWhatActivityV2.G, textStatusDoWhatActivityV2.P, null, null, null, false, false, 124, null);
        textStatusDoWhatActivityV2.X6();
        MMEditText mMEditText = textStatusDoWhatActivityV2.D;
        if (mMEditText != null) {
            mMEditText.requestFocus();
        }
        textStatusDoWhatActivityV2.showVKB();
    }
}
