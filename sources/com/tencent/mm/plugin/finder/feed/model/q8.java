package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.ArrayList;
import wq4.qo2;
import wq4.vk2;
import wq4.yo2;

/* loaded from: classes2.dex */
public final class q8 extends IResponse {

    /* renamed from: a, reason: collision with root package name */
    public Object f102422a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f102423b;

    /* renamed from: c, reason: collision with root package name */
    public yo2 f102424c;

    /* renamed from: d, reason: collision with root package name */
    public qo2 f102425d;

    /* renamed from: e, reason: collision with root package name */
    public vk2 f102426e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8(int i16, int i17, String str, Object obj, int i18, kotlin.jvm.internal.i iVar) {
        super(i16, i17, str);
        obj = (i18 & 8) != 0 ? null : obj;
        this.f102422a = obj;
    }
}
