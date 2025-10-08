package com.tencent.mm.plugin.appbrand.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaEntryInfo;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes.dex */
public class WxaBindBizInfoView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public List f85764d;

    /* renamed from: e, reason: collision with root package name */
    public View f85765e;

    /* renamed from: f, reason: collision with root package name */
    public View f85766f;

    static {
        is4.a.b(a3.f181960a, 15);
        is4.a.b(a3.f181960a, 30);
    }

    public WxaBindBizInfoView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        a();
    }

    public final void a() {
        this.f85764d = new LinkedList();
        View viewInflate = View.inflate(getContext(), R.layout.f44175gd, this);
        this.f85765e = viewInflate.findViewById(R.id.g6m);
        this.f85766f = viewInflate.findViewById(R.id.jqk);
    }

    public List<WxaAttributes$WxaEntryInfo> getWxaEntryInfoList() {
        return this.f85764d;
    }

    public WxaBindBizInfoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }
}
