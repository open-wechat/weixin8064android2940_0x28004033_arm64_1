package com.tencent.mm.ui.chatting.component;

import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mm.autogen.mmdata.rpt.StoryChatTopBarEntranceExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryDoubleTapHeadViewStruct;
import com.tencent.mm.autogen.mmdata.rpt.StoryPreviewReportStruct;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@ym.c(exportInterface = fd.class)
/* loaded from: classes4.dex */
public class sh extends a implements fd {

    /* renamed from: e */
    public final List f188088e = Collections.synchronizedList(new ArrayList());

    /* renamed from: f */
    public final List f188089f = Collections.synchronizedList(new ArrayList());

    /* renamed from: g */
    public boolean f188090g = true;

    /* renamed from: h */
    public final SparseArray f188091h = new SparseArray();

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StoryStateComponent", "onChattingEnterAnimEnd: hashCode:%s", Integer.valueOf(hashCode()));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StoryStateComponent", "onComponentUnInstall: hashCode:%s", Integer.valueOf(hashCode()));
        this.f188088e.clear();
        this.f188091h.clear();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StoryStateComponent", "onChattingExitAnimStart: hashCode:%s", Integer.valueOf(hashCode()));
        this.f188088e.clear();
        this.f188091h.clear();
        StoryPreviewReportStruct storyPreviewReportStruct = d24.d.f207630d;
        storyPreviewReportStruct.f58000g = storyPreviewReportStruct.b("SourceUserName", "", false);
        StoryPreviewReportStruct storyPreviewReportStruct2 = d24.d.f207630d;
        storyPreviewReportStruct2.f57999f = 0L;
        storyPreviewReportStruct2.f58001h = 0L;
        StoryDoubleTapHeadViewStruct storyDoubleTapHeadViewStruct = d24.d.f207637k;
        storyDoubleTapHeadViewStruct.f57971d = storyDoubleTapHeadViewStruct.b("SourceUserName", "", true);
        storyDoubleTapHeadViewStruct.f57972e = 0L;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        long j16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StoryStateComponent", "onChattingResume: hashCode:%s", Integer.valueOf(hashCode()));
        StoryDoubleTapHeadViewStruct storyDoubleTapHeadViewStruct = d24.d.f207637k;
        int i16 = 1;
        storyDoubleTapHeadViewStruct.f57971d = storyDoubleTapHeadViewStruct.b("SourceUserName", this.f186947d.v(), true);
        if (this.f188090g) {
            j16 = 2;
        } else {
            String strV = this.f186947d.v();
            if (TextUtils.isEmpty(strV)) {
                i16 = 0;
            } else if (!kotlin.jvm.internal.o.b(v14.w.f377876t.e(), strV)) {
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strV, true);
                i16 = d3VarN.w2() ? 3 : d3VarN.u2() ? 4 : 5;
            }
            j16 = i16;
        }
        storyDoubleTapHeadViewStruct.f57972e = j16;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StoryStateComponent", "onChattingPause: hashCode:%s", Integer.valueOf(hashCode()));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StoryStateComponent", "onChattingEnterAnimStart: user %s hashCode:%s", this.f186947d.v(), Integer.valueOf(hashCode()));
        this.f186947d.f315264l.removeOptionMenu(3);
        this.f188088e.clear();
        this.f188089f.clear();
        ((d6) ((hx4.y) this.f186947d.f315255c.a(hx4.y.class))).f187227f = 0;
        String strV = this.f186947d.v();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strV)) {
            this.f188090g = com.tencent.mm.storage.d3.E4(strV);
        }
        StoryChatTopBarEntranceExposeStruct storyChatTopBarEntranceExposeStruct = d24.d.f207636j;
        storyChatTopBarEntranceExposeStruct.f57943d = storyChatTopBarEntranceExposeStruct.b("UserName", this.f186947d.v(), true);
        boolean z16 = this.f188090g;
        storyChatTopBarEntranceExposeStruct.f57944e = z16 ? 4L : 5L;
        storyChatTopBarEntranceExposeStruct.f57945f = 0L;
        if (z16) {
            this.f186947d.f315270r = com.tencent.mm.ui.y2.a(String.valueOf(4L));
        } else {
            this.f186947d.f315270r = com.tencent.mm.ui.y2.a(String.valueOf(5L));
        }
    }
}
