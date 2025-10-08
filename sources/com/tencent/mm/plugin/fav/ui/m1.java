package com.tencent.mm.plugin.fav.ui;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragment;

/* loaded from: classes7.dex */
public class m1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f95585d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Fragment f95586e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.snackbar.g f95587f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.snackbar.h f95588g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Activity f95589h;

    public m1(DialogInterface.OnClickListener onClickListener, Fragment fragment, com.tencent.mm.ui.widget.snackbar.g gVar, com.tencent.mm.ui.widget.snackbar.h hVar, Activity activity) {
        this.f95585d = onClickListener;
        this.f95586e = fragment;
        this.f95587f = gVar;
        this.f95588g = hVar;
        this.f95589h = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        DialogInterface.OnClickListener onClickListener = this.f95585d;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, -2);
        }
        com.tencent.mm.ui.widget.snackbar.h hVar = this.f95588g;
        com.tencent.mm.ui.widget.snackbar.g gVar = this.f95587f;
        Fragment fragment = this.f95586e;
        if (fragment == null) {
            Activity activity = this.f95589h;
            com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.cbq), activity.getString(R.string.c_a), activity, gVar, hVar);
            return;
        }
        fragment.getView();
        if (fragment instanceof MMFragment) {
            ((MMFragment) fragment).getContentView();
        }
        com.tencent.mm.ui.widget.snackbar.j.b(fragment.getActivity().getString(R.string.cbq), fragment.getActivity().getString(R.string.c_a), fragment.getContext(), gVar, hVar);
    }
}
