package com.tencent.mm.plugin.game.chatroom.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.MRecyclerView;
import com.tencent.mm.plugin.game.autogen.chatroom.MyChatroomInfo;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class ChatRoomListCard extends MRecyclerView {

    /* renamed from: c2, reason: collision with root package name */
    public static int f130491c2;
    public Context Y1;
    public long Z1;

    /* renamed from: a2, reason: collision with root package name */
    public long f130492a2;

    /* renamed from: b2, reason: collision with root package name */
    public z f130493b2;

    public ChatRoomListCard(Context context, AttributeSet attributeSet) throws JSONException {
        super(context, attributeSet);
        j1(context);
    }

    public final void j1(Context context) throws JSONException {
        this.Y1 = context;
        this.Z1 = ((Activity) context).getIntent().getLongExtra("game_report_sourceid", 0L);
        long longExtra = ((Activity) this.Y1).getIntent().getLongExtra("game_report_ssid", 0L);
        this.f130492a2 = longExtra;
        com.tencent.mm.game.report.g.f64197a.p(0L, 1L, 0L, longExtra, this.Z1);
        f130491c2 = is4.a.b(context, 400);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.Q(1);
        setLayoutManager(linearLayoutManager);
        setItemAnimator(null);
        z zVar = new z(this);
        this.f130493b2 = zVar;
        setAdapter(zVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatRoomListCard", "onAttachedToWindow", null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatRoomListCard", "onDetachedFromWindow", null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i16, int i17) {
        int size = View.MeasureSpec.getSize(i17);
        int i18 = f130491c2;
        if (i18 <= size && i18 > 0) {
            i17 = View.MeasureSpec.makeMeasureSpec(Float.valueOf(i18).intValue(), Integer.MIN_VALUE);
        }
        super.onMeasure(i16, i17);
    }

    public void setData(List<MyChatroomInfo> list) {
        z zVar = this.f130493b2;
        if (zVar != null) {
            if (list == null) {
                zVar.getClass();
                return;
            }
            LinkedList linkedList = (LinkedList) zVar.f130957d;
            linkedList.clear();
            linkedList.addAll(list);
            zVar.notifyDataSetChanged();
        }
    }

    public ChatRoomListCard(Context context, AttributeSet attributeSet, int i16) throws JSONException {
        super(context, attributeSet, i16);
        j1(context);
    }
}
