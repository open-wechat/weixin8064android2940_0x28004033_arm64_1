package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class vh extends oh {

    /* renamed from: d, reason: collision with root package name */
    public View f192873d;

    /* renamed from: e, reason: collision with root package name */
    public final List f192874e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public ImageView f192875f;

    /* renamed from: g, reason: collision with root package name */
    public View f192876g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f192877h;

    /* renamed from: i, reason: collision with root package name */
    public View f192878i;

    /* renamed from: j, reason: collision with root package name */
    public MMNeat7extView f192879j;

    /* renamed from: k, reason: collision with root package name */
    public MMNeat7extView f192880k;

    /* renamed from: l, reason: collision with root package name */
    public View f192881l;

    /* renamed from: m, reason: collision with root package name */
    public MMNeat7extView f192882m;

    @Override // com.tencent.mm.ui.chatting.viewitems.oh
    public void a(View view) {
        ViewStub viewStub;
        if (this.f191989a == null && (viewStub = (ViewStub) view.findViewById(R.id.s_o)) != null) {
            viewStub.inflate();
            View viewFindViewById = view.findViewById(R.id.rfg);
            this.f191989a = viewFindViewById;
            this.f192873d = viewFindViewById.findViewById(R.id.rf8);
            List list = this.f192874e;
            if (((ArrayList) list).isEmpty()) {
                ((ArrayList) list).add((ImageView) this.f191989a.findViewById(R.id.rf_));
                ((ArrayList) list).add((ImageView) this.f191989a.findViewById(R.id.rfa));
                ((ArrayList) list).add((ImageView) this.f191989a.findViewById(R.id.rfb));
            }
            this.f192875f = (ImageView) this.f191989a.findViewById(R.id.l3k);
            this.f192876g = this.f191989a.findViewById(R.id.rfc);
            this.f192877h = (TextView) this.f191989a.findViewById(R.id.cbj);
            this.f192878i = this.f191989a.findViewById(R.id.rfe);
            this.f192879j = (MMNeat7extView) this.f191989a.findViewById(R.id.rfd);
            this.f192880k = (MMNeat7extView) this.f191989a.findViewById(R.id.rff);
            this.f192881l = this.f191989a.findViewById(R.id.dy9);
            this.f192882m = (MMNeat7extView) this.f191989a.findViewById(R.id.s8g);
        }
    }
}
