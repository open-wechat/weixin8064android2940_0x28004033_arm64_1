package com.tencent.mm.plugin.finder.viewmodel.component;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import wq4.wc2;

/* loaded from: classes2.dex */
public final class is {

    /* renamed from: a, reason: collision with root package name */
    public ks f126690a;

    /* renamed from: b, reason: collision with root package name */
    public long f126691b;

    /* renamed from: c, reason: collision with root package name */
    public int f126692c;

    /* renamed from: d, reason: collision with root package name */
    public int f126693d;

    /* renamed from: e, reason: collision with root package name */
    public final List f126694e;

    /* renamed from: f, reason: collision with root package name */
    public final List f126695f;

    /* renamed from: g, reason: collision with root package name */
    public List f126696g;

    /* renamed from: h, reason: collision with root package name */
    public String f126697h;

    /* renamed from: i, reason: collision with root package name */
    public final Map f126698i;

    /* renamed from: j, reason: collision with root package name */
    public wc2 f126699j;

    /* renamed from: k, reason: collision with root package name */
    public wc2 f126700k;

    /* renamed from: l, reason: collision with root package name */
    public di5.a f126701l;

    public is(ks showState, long j16, int i16, int i17, List list, List list2, List list3, String str, Map map, wc2 wc2Var, wc2 wc2Var2, di5.a aVar, int i18, kotlin.jvm.internal.i iVar) {
        long j17 = (i18 & 2) != 0 ? 0L : j16;
        int i19 = (i18 & 4) != 0 ? 0 : i16;
        int i26 = (i18 & 8) == 0 ? i17 : 0;
        List shownQuestionIdList = (i18 & 16) != 0 ? new ArrayList() : list;
        List selectedAnswerIdList = (i18 & 32) != 0 ? new ArrayList() : list2;
        List npsSelectedAnswerIds = (i18 & 64) != 0 ? new ArrayList() : list3;
        String npsInputAnswerTxt = (i18 & 128) != 0 ? "" : str;
        Map questionShowTimeMap = (i18 & 256) != 0 ? new LinkedHashMap() : map;
        wc2 wc2Var3 = (i18 & 512) != 0 ? null : wc2Var;
        wc2 wc2Var4 = (i18 & 1024) != 0 ? null : wc2Var2;
        di5.a aVar2 = (i18 & 2048) == 0 ? aVar : null;
        kotlin.jvm.internal.o.g(showState, "showState");
        kotlin.jvm.internal.o.g(shownQuestionIdList, "shownQuestionIdList");
        kotlin.jvm.internal.o.g(selectedAnswerIdList, "selectedAnswerIdList");
        kotlin.jvm.internal.o.g(npsSelectedAnswerIds, "npsSelectedAnswerIds");
        kotlin.jvm.internal.o.g(npsInputAnswerTxt, "npsInputAnswerTxt");
        kotlin.jvm.internal.o.g(questionShowTimeMap, "questionShowTimeMap");
        this.f126690a = showState;
        this.f126691b = j17;
        this.f126692c = i19;
        this.f126693d = i26;
        this.f126694e = shownQuestionIdList;
        this.f126695f = selectedAnswerIdList;
        this.f126696g = npsSelectedAnswerIds;
        this.f126697h = npsInputAnswerTxt;
        this.f126698i = questionShowTimeMap;
        this.f126699j = wc2Var3;
        this.f126700k = wc2Var4;
        this.f126701l = aVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof is)) {
            return false;
        }
        is isVar = (is) obj;
        return this.f126690a == isVar.f126690a && this.f126691b == isVar.f126691b && this.f126692c == isVar.f126692c && this.f126693d == isVar.f126693d && kotlin.jvm.internal.o.b(this.f126694e, isVar.f126694e) && kotlin.jvm.internal.o.b(this.f126695f, isVar.f126695f) && kotlin.jvm.internal.o.b(this.f126696g, isVar.f126696g) && kotlin.jvm.internal.o.b(this.f126697h, isVar.f126697h) && kotlin.jvm.internal.o.b(this.f126698i, isVar.f126698i) && kotlin.jvm.internal.o.b(this.f126699j, isVar.f126699j) && kotlin.jvm.internal.o.b(this.f126700k, isVar.f126700k) && kotlin.jvm.internal.o.b(this.f126701l, isVar.f126701l);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.f126690a.hashCode() * 31) + Long.hashCode(this.f126691b)) * 31) + Integer.hashCode(this.f126692c)) * 31) + Integer.hashCode(this.f126693d)) * 31) + this.f126694e.hashCode()) * 31) + this.f126695f.hashCode()) * 31) + this.f126696g.hashCode()) * 31) + this.f126697h.hashCode()) * 31) + this.f126698i.hashCode()) * 31;
        wc2 wc2Var = this.f126699j;
        int iHashCode2 = (iHashCode + (wc2Var == null ? 0 : wc2Var.hashCode())) * 31;
        wc2 wc2Var2 = this.f126700k;
        int iHashCode3 = (iHashCode2 + (wc2Var2 == null ? 0 : wc2Var2.hashCode())) * 31;
        di5.a aVar = this.f126701l;
        return iHashCode3 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "NpsShowInfo(showState=" + this.f126690a + ", startShowTime=" + this.f126691b + ", showCount=" + this.f126692c + ", index=" + this.f126693d + ", shownQuestionIdList=" + this.f126694e + ", selectedAnswerIdList=" + this.f126695f + ", npsSelectedAnswerIds=" + this.f126696g + ", npsInputAnswerTxt=" + this.f126697h + ", questionShowTimeMap=" + this.f126698i + ", showingQuestion=" + this.f126699j + ", prepareQuestion=" + this.f126700k + ", prepareOnPopupEnd=" + this.f126701l + ')';
    }
}
