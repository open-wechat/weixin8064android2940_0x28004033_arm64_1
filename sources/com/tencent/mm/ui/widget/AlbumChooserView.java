package com.tencent.mm.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import y45.d;

/* loaded from: classes10.dex */
public class AlbumChooserView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f197853d;

    /* renamed from: e, reason: collision with root package name */
    public WeImageView f197854e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f197855f;

    /* renamed from: g, reason: collision with root package name */
    public d f197856g;

    public AlbumChooserView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f197855f = false;
        a(context);
    }

    public final void a(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44089di, (ViewGroup) this, true);
        this.f197853d = (TextView) viewInflate.findViewById(R.id.f39557ou);
        WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.f39556ot);
        this.f197854e = weImageView;
        weImageView.setRotation(90.0f);
        setOnClickListener(new y45.a(this));
    }

    public void setOnAlbumChooserViewClick(d dVar) {
        this.f197856g = dVar;
    }

    public AlbumChooserView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f197855f = false;
        a(context);
    }
}
