package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMHorList;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class ExdeviceProfileAffectedUserView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public String f93754d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f93755e;

    /* renamed from: f, reason: collision with root package name */
    public MMHorList f93756f;

    /* renamed from: g, reason: collision with root package name */
    public u3 f93757g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f93758h;

    public ExdeviceProfileAffectedUserView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.a_1, (ViewGroup) this, true);
        this.f93755e = (TextView) viewInflate.findViewById(R.id.l88);
        MMHorList mMHorList = (MMHorList) viewInflate.findViewById(R.id.l87);
        this.f93756f = mMHorList;
        mMHorList.setCenterInParent(true);
        int iB = is4.a.b(context, 44);
        this.f93756f.setOverScrollEnabled(true);
        this.f93756f.setItemWidth(iB);
        this.f93756f.setCenterInParent(true);
        u3 u3Var = new u3(this, null);
        this.f93757g = u3Var;
        this.f93756f.setAdapter((ListAdapter) u3Var);
        this.f93756f.setOnItemClickListener(new p3(this, context));
        this.f93755e.setOnClickListener(new q3(this));
        setOnClickListener(new r3(this));
        setVisibility(8);
    }

    public void setAffectedUserInfo(ArrayList<String> arrayList) {
        this.f93758h = arrayList;
        if (arrayList == null || arrayList.size() == 0) {
            this.f93755e.setText("");
            setVisibility(8);
        } else {
            setVisibility(0);
            this.f93755e.setText(getResources().getString(R.string.c4_, Integer.valueOf(this.f93758h.size())));
            this.f93757g.notifyDataSetChanged();
        }
    }

    public void setUsername(String str) {
        this.f93754d = str;
    }
}
