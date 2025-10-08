package com.tencent.mm.plugin.component.editor;

import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f91215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f91216e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f91217f;

    public v(w wVar, Bitmap bitmap, String str) {
        this.f91217f = wVar;
        this.f91215d = bitmap;
        this.f91216e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f91217f;
        ImageView imageView = (ImageView) wVar.f91220d.findViewById(R.id.f43706p12);
        imageView.setImageBitmap(this.f91215d);
        imageView.setVisibility(0);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        com.tencent.mm.sdk.platformtools.i1.e(wVar.f91220d.getContext(), intent, new r6(this.f91216e), "video/*", false);
        try {
            EditorFileUI editorFileUI = wVar.f91220d;
            Intent intentCreateChooser = Intent.createChooser(intent, editorFileUI.getString(R.string.cdy));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intentCreateChooser);
            Collections.reverse(arrayList);
            ie0.a.d(editorFileUI, arrayList.toArray(), "com/tencent/mm/plugin/component/editor/EditorFileUI$8$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            editorFileUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(editorFileUI, "com/tencent/mm/plugin/component/editor/EditorFileUI$8$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception unused) {
            m2.e("MicroMsg.EditorFileUI", "startActivity fail, activity not found", null);
            tw4.e1.i(wVar.f91220d.getContext(), R.string.cbm, R.string.cbn);
        }
    }
}
