package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import java.util.LinkedList;
import wq4.h24;
import wq4.q04;
import wq4.rm6;

/* loaded from: classes10.dex */
public final class uc extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f122154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f122155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q04 f122156f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Canvas f122157g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bitmap f122158h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc(LinkedList linkedList, FinderSelectCoverUI finderSelectCoverUI, q04 q04Var, Canvas canvas, Bitmap bitmap) {
        super(2);
        this.f122154d = linkedList;
        this.f122155e = finderSelectCoverUI;
        this.f122156f = q04Var;
        this.f122157g = canvas;
        this.f122158h = bitmap;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        rm6 rm6Var;
        rm6 rm6Var2;
        rm6 rm6Var3;
        rm6 rm6Var4;
        Bitmap bitmap = (Bitmap) obj2;
        int iIndexOf = this.f122154d.indexOf(Long.valueOf(((Number) obj).longValue()));
        if (iIndexOf >= 0 && bitmap != null) {
            int i16 = FinderSelectCoverUI.H1;
            FinderSelectCoverUI finderSelectCoverUI = this.f122155e;
            float fC7 = finderSelectCoverUI.c7();
            int iB7 = (int) finderSelectCoverUI.b7();
            q04 q04Var = this.f122156f;
            boolean z16 = q04Var.getBoolean(13);
            Canvas canvas = this.f122157g;
            if (z16) {
                h24 h24Var = (h24) q04Var.getCustom(14);
                canvas.drawBitmap(bitmap, finderSelectCoverUI.W6((h24Var == null || (rm6Var4 = (rm6) h24Var.getCustom(6)) == null) ? 0 : rm6Var4.getInteger(0), (h24Var == null || (rm6Var3 = (rm6) h24Var.getCustom(6)) == null) ? 0 : rm6Var3.getInteger(3), (h24Var == null || (rm6Var2 = (rm6) h24Var.getCustom(6)) == null) ? 0 : rm6Var2.getInteger(2), (h24Var == null || (rm6Var = (rm6) h24Var.getCustom(6)) == null) ? 0 : rm6Var.getInteger(1), (int) fC7, iB7), new Rect((int) (iIndexOf * fC7), 0, (int) ((iIndexOf + 1) * fC7), iB7), (Paint) null);
            } else {
                canvas.drawBitmap(com.tencent.mm.sdk.platformtools.x.f0(bitmap, (int) fC7, iB7, false), iIndexOf * ((float) Math.floor(fC7)), 0.0f, (Paint) null);
            }
            finderSelectCoverUI.runOnUiThread(new tc(finderSelectCoverUI, this.f122158h));
        }
        return oh5.f0.f319900a;
    }
}
