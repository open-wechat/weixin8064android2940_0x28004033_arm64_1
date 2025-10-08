package com.tencent.mm.plugin.game.chatroom.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomPanel;
import com.tencent.mm.plugin.game.autogen.chatroom.Panel;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bB%\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u0002\u00a2\u0006\u0004\b\n\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/game/chatroom/view/ChatRoomPanelController;", "Landroid/widget/LinearLayout;", "", "pageCount", "Loh5/f0;", "setDotView", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "game-chatroom_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class ChatRoomPanelController extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final long f130510d;

    /* renamed from: e, reason: collision with root package name */
    public final long f130511e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.o3 f130512f;

    /* renamed from: g, reason: collision with root package name */
    public final gu2.a f130513g;

    /* renamed from: h, reason: collision with root package name */
    public ChatroomPanel f130514h;

    /* renamed from: i, reason: collision with root package name */
    public int f130515i;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f130516m;

    public ChatRoomPanelController(Context context, long j16, long j17) {
        super(context, null);
        gu2.a aVarA = gu2.a.a(LayoutInflater.from(getContext()), this, true);
        this.f130513g = aVarA;
        this.f130516m = new HashMap();
        aVarA.f256109c.setOnScreenChangedListener(new l0(this));
        aVarA.f256110d.setOnClickListener(new m0(this));
        aVarA.f256108b.setDarkStyle(true);
        this.f130510d = j16;
        this.f130511e = j17;
    }

    private final void setDotView(int i16) {
        gu2.a aVar = this.f130513g;
        if (i16 < 2) {
            aVar.f256108b.setVisibility(8);
        } else {
            aVar.f256108b.setVisibility(0);
            aVar.f256108b.setDotCount(i16);
        }
    }

    public final void a(int i16, ChatroomPanel chatroomPanel) {
        this.f130516m.put(Integer.valueOf(i16), Boolean.TRUE);
        int i17 = i16 * 8;
        int size = (i16 + 1) * 8;
        if (chatroomPanel.panel_list.size() <= size) {
            size = chatroomPanel.panel_list.size();
        }
        List<Panel> listSubList = chatroomPanel.panel_list.subList(i17, size);
        kotlin.jvm.internal.o.f(listSubList, "subList(...)");
        int i18 = 0;
        for (Object obj : listSubList) {
            int i19 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
            long j16 = (i16 * 4 * 2) + i19;
            long j17 = this.f130510d;
            long j18 = this.f130511e;
            String str = ((Panel) obj).desc;
            if (str == null) {
                str = "";
            }
            fVar.c(j16, 1L, j17, j18, str);
            i18 = i19;
        }
    }

    public final void b(ChatroomPanel chatroomPanel) {
        if (chatroomPanel == null || x8.L0(chatroomPanel.panel_list)) {
            return;
        }
        this.f130514h = chatroomPanel;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(getContext(), 0, 0, true, true);
        this.f130512f = o3Var;
        if (o3Var.h()) {
            return;
        }
        int size = ((chatroomPanel.panel_list.size() - 1) / 8) + 1;
        this.f130515i = size;
        setDotView(size);
        int i16 = this.f130515i;
        int i17 = 0;
        while (i17 < i16) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            gu2.a aVar = this.f130513g;
            View viewInflate = layoutInflaterFrom.inflate(R.layout.f44490ry, (ViewGroup) aVar.f256109c, false);
            PanelGridView panelGridView = (PanelGridView) viewInflate.findViewById(R.id.f40299bg4);
            panelGridView.Y1 = this.f130510d;
            panelGridView.Z1 = this.f130511e;
            aVar.f256109c.addView(viewInflate, new LinearLayout.LayoutParams(-1, -2));
            int i18 = i17 * 8;
            int i19 = i17 + 1;
            int size2 = i19 * 8;
            if (chatroomPanel.panel_list.size() <= size2) {
                size2 = chatroomPanel.panel_list.size();
            }
            panelGridView.setData(chatroomPanel.panel_list.subList(i18, size2));
            if (i17 == 0) {
                a(0, chatroomPanel);
            }
            panelGridView.f130612a2 = new n0(this);
            i17 = i19;
        }
        o3Var.k(this, 0, 0);
        o3Var.A();
    }

    public ChatRoomPanelController(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        gu2.a aVarA = gu2.a.a(LayoutInflater.from(getContext()), this, true);
        this.f130513g = aVarA;
        this.f130516m = new HashMap();
        aVarA.f256109c.setOnScreenChangedListener(new l0(this));
        aVarA.f256110d.setOnClickListener(new m0(this));
        aVarA.f256108b.setDarkStyle(true);
    }

    public ChatRoomPanelController(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        gu2.a aVarA = gu2.a.a(LayoutInflater.from(getContext()), this, true);
        this.f130513g = aVarA;
        this.f130516m = new HashMap();
        aVarA.f256109c.setOnScreenChangedListener(new l0(this));
        aVarA.f256110d.setOnClickListener(new m0(this));
        aVarA.f256108b.setDarkStyle(true);
    }
}
