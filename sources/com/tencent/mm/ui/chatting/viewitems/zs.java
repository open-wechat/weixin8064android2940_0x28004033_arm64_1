package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.view.ChattingAvatarImageView;

/* loaded from: classes7.dex */
public class zs extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public LinearLayout f193225b;

    /* renamed from: c, reason: collision with root package name */
    public final dt f193226c = new dt();

    /* renamed from: d, reason: collision with root package name */
    public rt f193227d;

    /* renamed from: e, reason: collision with root package name */
    public final rt f193228e;

    /* renamed from: f, reason: collision with root package name */
    public final et f193229f;

    /* renamed from: g, reason: collision with root package name */
    public final rt f193230g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f193231h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f193232i;

    /* renamed from: j, reason: collision with root package name */
    public final f f193233j;

    public zs() {
        rt rtVar = new rt(false);
        this.f193227d = rtVar;
        this.f193228e = new rt(true);
        this.f193229f = new et();
        this.f193230g = rtVar;
        this.f193233j = new f();
    }

    public g0 a(View view) {
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.avatarIV = (ChattingAvatarImageView) view.findViewById(R.id.f40328bk1);
        this.timeTV = (TextView) view.findViewById(R.id.f40375br1);
        this.f193225b = (LinearLayout) view.findViewById(R.id.bkn);
        View viewFindViewById = view.findViewById(R.id.bn8);
        dt dtVar = this.f193226c;
        dtVar.f190836a = viewFindViewById;
        dtVar.f190837b = view.findViewById(R.id.f41690gy2);
        dtVar.f190840e = (TextView) dtVar.f190836a.findViewById(R.id.obc);
        dtVar.f190842g = (LinearLayout) dtVar.f190836a.findViewById(R.id.f40709d03);
        dtVar.f190841f = this.f193225b.findViewById(R.id.bn7);
        dtVar.f190843h = this.f193225b.findViewById(R.id.mmw);
        dtVar.f190838c = view.findViewById(R.id.jrz);
        dtVar.f190839d = view.findViewById(R.id.f42354js0);
        dtVar.f190844i = (ImageView) view.findViewById(R.id.qom);
        this.f193227d.f192319a = view.findViewById(R.id.bn6);
        View viewFindViewById2 = view.findViewById(R.id.bn9);
        rt rtVar = this.f193228e;
        rtVar.f192319a = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.f40350i33);
        et etVar = this.f193229f;
        etVar.f190962a = viewFindViewById3;
        rt rtVar2 = this.f193227d;
        f fVar = this.f193233j;
        rtVar2.a(fVar);
        rtVar.a(fVar);
        etVar.f190963b = (TextView) ((ViewGroup) etVar.f190962a).findViewById(R.id.gos);
        this.f193231h = (ImageView) view.findViewById(R.id.f40348bn4);
        this.f193232i = (TextView) view.findViewById(R.id.f40349i32);
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f193225b;
    }
}
