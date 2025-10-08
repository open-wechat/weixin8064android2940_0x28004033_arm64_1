package com.tencent.mm.plugin.downloader_app.search;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.AttributeSet;
import android.util.Base64;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.plugin.downloader.event.c;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hx.i1;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import r75.a0;
import ws1.h;
import ws1.i;
import ws1.l;
import ws1.m;

/* loaded from: classes9.dex */
public class DownloadSearchListView extends MRecyclerView implements a0 {
    public final Context Y1;
    public h Z1;

    /* renamed from: a2, reason: collision with root package name */
    public List f91968a2;

    /* renamed from: b2, reason: collision with root package name */
    public List f91969b2;

    /* renamed from: c2, reason: collision with root package name */
    public final i1 f91970c2;

    public DownloadSearchListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f91970c2 = new i(this);
        this.Y1 = context;
    }

    private void setData(List<l> list) {
        h hVar = this.Z1;
        ArrayList arrayList = hVar.f416874f;
        arrayList.clear();
        if (!x8.L0(list)) {
            arrayList.addAll(list);
        }
        hVar.notifyDataSetChanged();
    }

    public void j1(String str) {
        if (x8.K0(str)) {
            return;
        }
        boolean zK0 = x8.K0(str);
        Context context = this.Y1;
        if (!zK0) {
            l.a(context, str);
            SharedPreferences sharedPreferences = context.getSharedPreferences("search_history_href", 0);
            String string = sharedPreferences.getString("search_history_list", "");
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(Base64.encodeToString(str.getBytes(), 0));
            stringBuffer.append(";");
            stringBuffer.append(string);
            String[] strArrSplit = stringBuffer.toString().split(";");
            stringBuffer.setLength(0);
            for (int i16 = 0; i16 < strArrSplit.length && i16 < 10; i16++) {
                stringBuffer.append(strArrSplit[i16]);
                stringBuffer.append(";");
            }
            sharedPreferences.edit().putString("search_history_list", stringBuffer.toString()).commit();
        }
        this.f91968a2 = l.b(context);
    }

    public void k1() {
        this.Y1.getSharedPreferences("search_history_href", 0).edit().putString("search_history_list", "").commit();
        List list = this.f91968a2;
        if (list != null) {
            list.clear();
        }
        setData(null);
    }

    public void l1(String str) {
        if (x8.K0(str)) {
            return;
        }
        Context context = this.Y1;
        l.a(context, str);
        List<l> listB = l.b(context);
        this.f91968a2 = listB;
        setData(listB);
    }

    public void m1() {
        setData(null);
    }

    public void n1() {
        setVisibility(0);
        if (x8.L0(this.f91968a2)) {
            this.f91968a2 = l.b(this.Y1);
        }
        setData(this.f91968a2);
    }

    public void o1(List list) {
        setVisibility(0);
        ((ArrayList) this.f91969b2).clear();
        if (!x8.L0(list)) {
            ((ArrayList) this.f91969b2).addAll(list);
        }
        setData(this.f91969b2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        m2.j("MicroMsg.DownloadSearchListView", "onAttachedToWindow", null);
        super.onAttachedToWindow();
        i1 i1Var = this.f91970c2;
        if (i1Var != null) {
            ((CopyOnWriteArraySet) c.f91548f).add(i1Var);
        } else {
            c cVar = c.f91546d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        m2.j("MicroMsg.DownloadSearchListView", "onDetachedFromWindow", null);
        super.onDetachedFromWindow();
        i1 i1Var = this.f91970c2;
        if (i1Var != null) {
            ((CopyOnWriteArraySet) c.f91548f).remove(i1Var);
        } else {
            c cVar = c.f91546d;
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        setLayoutManager(new LinearLayoutManager(getContext()));
        Context context = this.Y1;
        h hVar = new h(context, this);
        this.Z1 = hVar;
        setAdapter(hVar);
        N(new m(getResources()));
        this.f91968a2 = l.b(context);
        this.f91969b2 = new ArrayList();
    }

    public DownloadSearchListView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f91970c2 = new i(this);
        this.Y1 = context;
    }
}
