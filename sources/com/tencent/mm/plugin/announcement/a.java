package com.tencent.mm.plugin.announcement;

/* loaded from: classes7.dex */
public class a implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ ChatroomNoticeUI f70339a;

    public a(ChatroomNoticeUI chatroomNoticeUI) {
        this.f70339a = chatroomNoticeUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        String str = fVar.f66522c;
        int i18 = ChatroomNoticeUI.f70316y0;
        this.f70339a.i7(i16, i17, str);
        return null;
    }
}
