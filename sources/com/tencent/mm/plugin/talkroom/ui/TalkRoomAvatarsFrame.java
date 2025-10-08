package com.tencent.mm.plugin.talkroom.ui;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.MMHorList;
import is4.a;
import java.util.List;
import w34.d;
import w34.e;
import w34.g;

/* loaded from: classes12.dex */
public class TalkRoomAvatarsFrame extends FrameLayout {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f162548m = 0;

    /* renamed from: d, reason: collision with root package name */
    public final int f162549d;

    /* renamed from: e, reason: collision with root package name */
    public MMHorList f162550e;

    /* renamed from: f, reason: collision with root package name */
    public g f162551f;

    /* renamed from: g, reason: collision with root package name */
    public q3 f162552g;

    /* renamed from: h, reason: collision with root package name */
    public e4 f162553h;

    /* renamed from: i, reason: collision with root package name */
    public String f162554i;

    public TalkRoomAvatarsFrame(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f162549d = a.b(null, 58);
        b();
    }

    public final void a() {
        g gVar = this.f162551f;
        String str = this.f162554i;
        gVar.f388851f = str;
        if (x8.K0(str)) {
            this.f162551f.notifyDataSetChanged();
            return;
        }
        if (this.f162550e.getIsTouching()) {
            return;
        }
        g gVar2 = this.f162551f;
        int iIndexOf = gVar2.f388849d.indexOf(this.f162554i);
        int i16 = this.f162549d;
        int i17 = iIndexOf * i16;
        int currentPosition = this.f162550e.getCurrentPosition();
        if (i17 < currentPosition) {
            this.f162550e.c(i17);
        } else if (i17 > currentPosition + (i16 * 4)) {
            this.f162550e.c(i17 - (i16 * 4));
        } else {
            this.f162551f.notifyDataSetChanged();
        }
    }

    public final void b() {
        View.inflate(getContext(), R.layout.cxo, this);
        MMHorList mMHorList = (MMHorList) findViewById(R.id.f41717h13);
        this.f162550e = mMHorList;
        mMHorList.setOverScrollEnabled(true);
        this.f162550e.setCenterInParent(true);
        this.f162550e.setItemWidth(this.f162549d);
        g gVar = new g(getContext());
        this.f162551f = gVar;
        this.f162550e.setAdapter((ListAdapter) gVar);
        this.f162552g = new q3(Looper.getMainLooper());
        this.f162550e.setHorListLitener(new d(this));
        this.f162553h = new e4(new e(this), false);
    }

    public void setCurMemeber(String str) {
        if (this.f162550e == null) {
            return;
        }
        if (x8.K0(this.f162554i) && x8.K0(str)) {
            return;
        }
        if (x8.K0(this.f162554i) || !this.f162554i.equals(str)) {
            this.f162554i = str;
            a();
        }
    }

    public void setMembersList(List<String> list) {
        g gVar = this.f162551f;
        if (gVar == null) {
            return;
        }
        if (list == null) {
            gVar.f388849d.clear();
        } else {
            gVar.f388849d = list;
        }
        gVar.notifyDataSetChanged();
    }

    public TalkRoomAvatarsFrame(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f162549d = a.b(null, 58);
        b();
    }
}
