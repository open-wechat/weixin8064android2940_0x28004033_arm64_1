package com.tencent.mm.plugin.record.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f146193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f146194e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1 f146195f;

    public i1(j1 j1Var, Bitmap bitmap, String str) {
        this.f146195f = j1Var;
        this.f146193d = bitmap;
        this.f146194e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        j1 j1Var = this.f146195f;
        ImageView imageView = (ImageView) j1Var.f146201d.findViewById(R.id.f43706p12);
        imageView.setImageBitmap(this.f146193d);
        imageView.setVisibility(0);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        com.tencent.mm.sdk.platformtools.i1.e(j1Var.f146201d.getContext(), intent, new r6(this.f146194e), "video/*", false);
        try {
            RecordMsgFileUI recordMsgFileUI = j1Var.f146201d;
            Intent intentCreateChooser = Intent.createChooser(intent, recordMsgFileUI.getString(R.string.cdy));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentCreateChooser);
            Collections.reverse(arrayList);
            ie0.a.d(recordMsgFileUI, arrayList.toArray(), "com/tencent/mm/plugin/record/ui/RecordMsgFileUI$7$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            recordMsgFileUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(recordMsgFileUI, "com/tencent/mm/plugin/record/ui/RecordMsgFileUI$7$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception unused) {
            m2.e("MicroMsg.RecordMsgFileUI", "startActivity fail, activity not found", null);
            tw4.e1.i(j1Var.f146201d.getContext(), R.string.cbm, R.string.cbn);
        }
    }
}
