package com.tencent.mm.plugin.wallet_core.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f170821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rf4.k f170822e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f170823f;

    public c(m mVar, View view, rf4.k kVar, l lVar) {
        this.f170821d = view;
        this.f170822e = kVar;
        this.f170823f = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Drawable bitmapDrawable;
        View view = this.f170821d;
        view.invalidate();
        rf4.k kVar = this.f170822e;
        String str = kVar.f345050b;
        int i16 = (xf4.q.f423118a.equals(str) || xf4.q.f423119b.equals(str)) ? R.drawable.chb : (xf4.q.f423126i.equals(str) || xf4.q.f423127j.equals(str)) ? R.drawable.che : (xf4.q.f423124g.equals(str) || xf4.q.f423125h.equals(str)) ? R.drawable.chg : (xf4.q.f423128k.equals(str) || xf4.q.f423129l.equals(str)) ? R.drawable.chk : (xf4.q.f423120c.equals(str) || xf4.q.f423121d.equals(str)) ? R.drawable.chl : (xf4.q.f423122e.equals(str) || xf4.q.f423123f.equals(str)) ? R.drawable.chq : -1;
        l lVar = this.f170823f;
        if (i16 != -1) {
            view.setBackgroundResource(i16);
            Resources resources = view.getResources();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            arrayList.add(resources);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/utils/BankcardLogoHelper$4", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
            ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/wallet_core/utils/BankcardLogoHelper$4", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
            int pixel = bitmapDecodeResource.getPixel(bitmapDecodeResource.getWidth() / 2, bitmapDecodeResource.getHeight() / 2);
            TextView textView = (TextView) lVar.f170884h.get();
            if (textView != null) {
                textView.setTextColor(pixel);
                return;
            }
            return;
        }
        if (x8.K0(kVar.f345050b)) {
            int i17 = kVar.f345053e;
            if (i17 > 0) {
                view.setBackgroundResource(i17);
                return;
            }
            return;
        }
        xf4.c1 c1Var = new xf4.c1(kVar.f345050b);
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        Bitmap bitmapD = yy0.w0.d(c1Var);
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(lVar);
        if (bitmapD != null) {
            try {
                byte[] ninePatchChunk = bitmapD.getNinePatchChunk();
                if (ninePatchChunk == null || !NinePatch.isNinePatchChunk(ninePatchChunk)) {
                    w6.h(c1Var.l());
                }
            } catch (Exception unused) {
            }
        }
        if (bitmapD != null) {
            Context context = view.getContext();
            try {
                byte[] ninePatchChunk2 = bitmapD.getNinePatchChunk();
                if (NinePatch.isNinePatchChunk(ninePatchChunk2)) {
                    bitmapDrawable = new NinePatchDrawable(context.getResources(), bitmapD, ninePatchChunk2, new Rect(), null);
                    bitmapDrawable.setBounds(0, 0, bitmapD.getWidth(), bitmapD.getHeight());
                } else {
                    bitmapDrawable = new BitmapDrawable(bitmapD);
                }
            } catch (Exception e16) {
                m2.f("MicroMsg.BankcardListAdapter", e16.getMessage(), null);
                m2.n("MicroMsg.BankcardListAdapter", e16, "", new Object[0]);
                bitmapDrawable = null;
            }
            view.setBackgroundDrawable(bitmapDrawable);
            int pixel2 = bitmapD.getPixel(bitmapD.getWidth() / 2, bitmapD.getHeight() / 2);
            TextView textView2 = (TextView) lVar.f170884h.get();
            if (textView2 != null) {
                textView2.setTextColor(pixel2);
            }
        }
    }
}
