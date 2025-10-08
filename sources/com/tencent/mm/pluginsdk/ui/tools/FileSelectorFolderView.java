package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class FileSelectorFolderView extends LinearLayout implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public FrameLayout f180925d;

    /* renamed from: e, reason: collision with root package name */
    public View f180926e;

    /* renamed from: f, reason: collision with root package name */
    public ListView f180927f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f180928g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f180929h;

    public FileSelectorFolderView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.f180928g = false;
        this.f180929h = false;
        a();
    }

    public final void a() throws Resources.NotFoundException {
        setOrientation(1);
        this.f180925d = new FrameLayout(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        this.f180925d.setVisibility(8);
        addView(this.f180925d, layoutParams);
        View view = new View(getContext());
        this.f180926e = view;
        view.setBackgroundColor(-872415232);
        this.f180926e.setOnClickListener(new h1(this));
        this.f180925d.addView(this.f180926e, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(getContext());
        this.f180927f = listView;
        listView.setCacheColorHint(0);
        this.f180927f.setBackgroundColor(getContext().getResources().getColor(R.color.f35335f));
        this.f180927f.setSelector(R.drawable.f38748ap3);
        this.f180927f.setOnItemClickListener(this);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.i_);
        this.f180927f.setPadding(dimensionPixelSize, dimensionPixelSize / 3, dimensionPixelSize, 0);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.f36438ay);
        layoutParams2.gravity = 80;
        this.f180925d.addView(this.f180927f, layoutParams2);
        this.f180927f.setAdapter((ListAdapter) new j1(getContext()));
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/FileSelectorFolderView", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        this.f180926e.performClick();
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorFolderView", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    public void setListener(i1 i1Var) {
    }

    public FileSelectorFolderView(Context context, AttributeSet attributeSet, int i16) throws Resources.NotFoundException {
        super(context, attributeSet, i16);
        this.f180928g = false;
        this.f180929h = false;
        a();
    }
}
