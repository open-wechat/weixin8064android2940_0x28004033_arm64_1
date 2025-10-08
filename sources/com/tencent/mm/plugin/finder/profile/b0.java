package com.tencent.mm.plugin.finder.profile;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class b0 implements q35.m {

    /* renamed from: d, reason: collision with root package name */
    public final Context f116391d;

    /* renamed from: e, reason: collision with root package name */
    public RefreshLoadMoreLayout f116392e;

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f116393f;

    /* renamed from: g, reason: collision with root package name */
    public MMProcessBar f116394g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f116395h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f116396i;

    /* renamed from: m, reason: collision with root package name */
    public z f116397m;

    /* renamed from: n, reason: collision with root package name */
    public di5.l f116398n;

    /* renamed from: o, reason: collision with root package name */
    public View f116399o;

    /* renamed from: p, reason: collision with root package name */
    public FTSSearchView f116400p;

    /* renamed from: q, reason: collision with root package name */
    public String f116401q;

    /* renamed from: r, reason: collision with root package name */
    public w f116402r;

    /* renamed from: s, reason: collision with root package name */
    public long f116403s;

    public b0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f116391d = context;
        this.f116395h = new LinkedList();
        this.f116396i = new LinkedList();
    }

    @Override // q35.m
    public boolean G0() {
        FTSEditTextView ftsEditText;
        b();
        FTSSearchView fTSSearchView = this.f116400p;
        if (fTSSearchView == null || (ftsEditText = fTSSearchView.getFtsEditText()) == null) {
            return true;
        }
        ftsEditText.h();
        return true;
    }

    @Override // q35.m
    public void R1(boolean z16) {
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    public final void a() {
        this.f116403s = System.currentTimeMillis();
        m2.j("Finder.FinderProfilePoiListView", "[clearSearch] lastQueryTime=" + this.f116403s, null);
        LinkedList linkedList = this.f116395h;
        linkedList.clear();
        linkedList.addAll(this.f116396i);
        c(linkedList.size());
        z zVar = this.f116397m;
        if (zVar != null) {
            zVar.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
    }

    public final void b() {
        FTSEditTextView ftsEditText;
        EditText editText;
        FTSSearchView fTSSearchView = this.f116400p;
        String strValueOf = String.valueOf((fTSSearchView == null || (ftsEditText = fTSSearchView.getFtsEditText()) == null || (editText = ftsEditText.getEditText()) == null) ? null : editText.getText());
        w wVar = this.f116402r;
        if (wVar != null) {
            String str = this.f116401q;
            long jCurrentTimeMillis = System.currentTimeMillis();
            m2.j("Finder.UserPoiHandler", "[requestPoiSearch] query=" + strValueOf + ", finderUsername=" + str + " queryTime=" + jCurrentTimeMillis, null);
            wVar.f(false);
            FinderProfilePoiDrawer finderProfilePoiDrawer = wVar.f117588g;
            if (finderProfilePoiDrawer != null) {
                finderProfilePoiDrawer.post(new t(strValueOf, str, wVar, jCurrentTimeMillis));
            }
        }
    }

    public final void c(int i16) {
        TextView textView;
        View view = this.f116399o;
        if (view == null || (textView = (TextView) view.findViewById(R.id.d4v)) == null) {
            return;
        }
        oj.o0(textView.getPaint(), 0.8f);
        Resources resources = textView.getContext().getResources();
        textView.setText(resources != null ? resources.getString(R.string.eul, Integer.valueOf(i16)) : null);
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        a();
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        if (str == null || str.length() == 0) {
            a();
        } else {
            b();
        }
    }
}
