package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import wq4.p51;
import wq4.vk2;

/* loaded from: classes2.dex */
public final class z1 extends IResponse {

    /* renamed from: a, reason: collision with root package name */
    public String f102626a;

    /* renamed from: b, reason: collision with root package name */
    public int f102627b;

    /* renamed from: c, reason: collision with root package name */
    public vk2 f102628c;

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f102629d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(int i16, int i17, String str, String tipsWording, p51 p51Var, String str2, int i18, vk2 vk2Var, com.tencent.mm.protobuf.g gVar, int i19, kotlin.jvm.internal.i iVar) {
        super(i16, i17, str);
        i18 = (i19 & 64) != 0 ? 1000 : i18;
        vk2Var = (i19 & 128) != 0 ? null : vk2Var;
        gVar = (i19 & 256) != 0 ? null : gVar;
        kotlin.jvm.internal.o.g(tipsWording, "tipsWording");
        this.f102626a = tipsWording;
        this.f102627b = i18;
        this.f102628c = vk2Var;
        this.f102629d = gVar;
    }
}
