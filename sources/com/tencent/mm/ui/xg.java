package com.tencent.mm.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class xg extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f199195d;

    /* renamed from: e, reason: collision with root package name */
    public EditText f199196e;

    /* renamed from: f, reason: collision with root package name */
    public ImageButton f199197f;

    /* renamed from: g, reason: collision with root package name */
    public String f199198g;

    /* renamed from: h, reason: collision with root package name */
    public wg f199199h;

    public xg(Context context) {
        super(context);
        this.f199195d = context;
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.f44011bg, (ViewGroup) this, true);
        ((ImageView) findViewById(R.id.actionbar_up_indicator_btn)).setOnClickListener(new tg(this));
        EditText editText = (EditText) findViewById(R.id.mdy);
        this.f199196e = editText;
        editText.requestFocus();
        ImageButton imageButton = (ImageButton) findViewById(R.id.bxn);
        this.f199197f = imageButton;
        imageButton.setOnClickListener(new ug(this));
        this.f199196e.addTextChangedListener(new vg(this));
    }

    public EditText getSearchEditText() {
        return this.f199196e;
    }

    public void setHint(String str) {
        this.f199198g = str;
    }

    public void setSearchViewListener(wg wgVar) {
        this.f199199h = wgVar;
    }
}
