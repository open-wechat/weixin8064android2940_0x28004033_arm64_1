package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class StoryFriendVisitPageExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57992d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f57993e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f57994f = "";

    @Override // ql3.a
    public int g() {
        return 18744;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f57992d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57993e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57994f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Storyid:0\r\nBrowseFriendsCount:");
        stringBuffer.append(this.f57992d);
        stringBuffer.append("\r\nCommentFriendsCount:");
        stringBuffer.append(this.f57993e);
        stringBuffer.append("\r\nStoryidStr:");
        stringBuffer.append(this.f57994f);
        return stringBuffer.toString();
    }
}
