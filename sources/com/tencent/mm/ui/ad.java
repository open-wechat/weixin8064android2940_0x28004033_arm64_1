package com.tencent.mm.ui;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;

/* loaded from: classes11.dex */
public abstract class ad {

    /* renamed from: a */
    public static final int[] f185542a = {R.attr.text, R.attr.hint, R.attr.contentDescription};

    /* renamed from: b */
    public static final int[] f185543b = {R.attr.contentDescription};

    /* renamed from: c */
    public static final int[] f185544c = {R.attr.textColor, R.attr.textColorHint, R.attr.background};

    /* renamed from: d */
    public static final int[] f185545d = {R.attr.textColor, R.attr.background};

    /* renamed from: e */
    public static final int[] f185546e = {R.attr.textColor, R.attr.button};

    /* renamed from: f */
    public static int f185547f;

    public static LayoutInflater a(LayoutInflater layoutInflater, Context context) {
        is4.a.q(context);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(context);
        xc xcVar = new xc(null);
        xcVar.f199185d = layoutInflaterCloneInContext;
        layoutInflaterCloneInContext.setFactory(xcVar);
        yc ycVar = new yc(layoutInflaterCloneInContext, layoutInflaterCloneInContext.getContext());
        xc xcVar2 = new xc(null);
        xcVar2.f199185d = ycVar;
        xcVar2.f199189h = xcVar;
        ycVar.setFactory(xcVar2);
        ycVar.f199276a = xcVar2;
        return ycVar;
    }

    public static LayoutInflater b(Context context) {
        is4.a.q(context);
        LayoutInflater layoutInflaterCloneInContext = LayoutInflater.from(context).cloneInContext(context);
        xc xcVar = new xc(null);
        xcVar.f199185d = layoutInflaterCloneInContext;
        layoutInflaterCloneInContext.setFactory(xcVar);
        yc ycVar = new yc(layoutInflaterCloneInContext, layoutInflaterCloneInContext.getContext());
        xc xcVar2 = new xc(null);
        xcVar2.f199185d = ycVar;
        xcVar2.f199189h = xcVar;
        ycVar.setFactory(xcVar2);
        ycVar.f199276a = xcVar2;
        return ycVar;
    }

    public static LayoutInflater c(LayoutInflater layoutInflater) {
        is4.a.q(layoutInflater.getContext());
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(layoutInflater.getContext());
        xc xcVar = new xc(null);
        xcVar.f199185d = layoutInflaterCloneInContext;
        layoutInflaterCloneInContext.setFactory(xcVar);
        yc ycVar = new yc(layoutInflaterCloneInContext, layoutInflaterCloneInContext.getContext());
        xc xcVar2 = new xc(null);
        xcVar2.f199185d = ycVar;
        xcVar2.f199189h = xcVar;
        ycVar.setFactory(xcVar2);
        ycVar.f199276a = xcVar2;
        return ycVar;
    }
}
