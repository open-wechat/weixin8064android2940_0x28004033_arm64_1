package com.tencent.mm.plugin.game.chatroom.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public final class t extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final String f130456d;

    /* renamed from: e, reason: collision with root package name */
    public final long f130457e;

    /* renamed from: f, reason: collision with root package name */
    public final long f130458f;

    /* renamed from: g, reason: collision with root package name */
    public final List f130459g;

    /* renamed from: h, reason: collision with root package name */
    public s f130460h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f130461i;

    public t(String chatroomName, long j16, long j17) {
        kotlin.jvm.internal.o.g(chatroomName, "chatroomName");
        this.f130456d = chatroomName;
        this.f130457e = j16;
        this.f130458f = j17;
        this.f130459g = new ArrayList();
        this.f130461i = new HashMap();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f130459g).size();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r23, int r24) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.ui.t.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bgz, (ViewGroup) null, false);
        int i17 = R.id.f41538gc3;
        TextView textView = (TextView) q5.b.a(viewInflate, R.id.f41538gc3);
        if (textView != null) {
            i17 = R.id.hke;
            MMRoundCornerImageView mMRoundCornerImageView = (MMRoundCornerImageView) q5.b.a(viewInflate, R.id.hke);
            if (mMRoundCornerImageView != null) {
                i17 = R.id.hyq;
                RelativeLayout relativeLayout = (RelativeLayout) q5.b.a(viewInflate, R.id.hyq);
                if (relativeLayout != null) {
                    i17 = R.id.okz;
                    TextView textView2 = (TextView) q5.b.a(viewInflate, R.id.okz);
                    if (textView2 != null) {
                        i17 = R.id.oog;
                        TextView textView3 = (TextView) q5.b.a(viewInflate, R.id.oog);
                        if (textView3 != null) {
                            i17 = R.id.oqm;
                            TextView textView4 = (TextView) q5.b.a(viewInflate, R.id.oqm);
                            if (textView4 != null) {
                                return new v(new gu2.f((RelativeLayout) viewInflate, textView, mMRoundCornerImageView, relativeLayout, textView2, textView3, textView4), this.f130456d, this.f130457e, this.f130458f);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i17)));
    }

    public final void v(List list) {
        kotlin.jvm.internal.o.g(list, "list");
        List listA = nu2.e.f314753a.a(list);
        List list2 = this.f130459g;
        ((ArrayList) list2).clear();
        ((ArrayList) list2).addAll(listA);
        this.f130461i.clear();
        notifyDataSetChanged();
    }
}
