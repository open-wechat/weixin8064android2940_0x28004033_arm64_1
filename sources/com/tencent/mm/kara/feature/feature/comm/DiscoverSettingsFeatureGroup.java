package com.tencent.mm.kara.feature.feature.comm;

import bg0.g;
import bg0.h;
import bg0.i;
import bg0.j;
import bg0.k;
import bg0.l;
import bg0.m;
import bg0.n;
import bg0.o;
import of0.a;
import yf0.e;

/* loaded from: classes9.dex */
public class DiscoverSettingsFeatureGroup extends e {

    @a
    public int channels;

    @a
    public int games;

    @a
    public int miniPrograms;

    @a
    public int moments;

    @a
    public int nearby;

    @a
    public int scan;

    @a
    public int search;

    @a
    public int shake;

    @a
    public int shopping;

    @a
    public int topStories;

    @Override // yf0.e, of0.b
    public void build() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        super.build();
        o oVar = o.f15347e;
        this.channels = ((Boolean) oVar.a("getFinder", new g(oVar))).booleanValue() ? 1 : 0;
        this.games = ((Boolean) oVar.a("getGame", new h(oVar))).booleanValue() ? 1 : 0;
        this.miniPrograms = ((Boolean) oVar.a("getAppbrand", new i(oVar))).booleanValue() ? 1 : 0;
        this.moments = ((Boolean) oVar.a("getSns", new j(oVar))).booleanValue() ? 1 : 0;
        this.nearby = 0;
        this.scan = ((Boolean) oVar.a("getScan", new k(oVar))).booleanValue() ? 1 : 0;
        this.search = ((Boolean) oVar.a("getSearch", new l(oVar))).booleanValue() ? 1 : 0;
        this.shake = ((Boolean) oVar.a("getShake", new m(oVar))).booleanValue() ? 1 : 0;
        this.shopping = ((Boolean) oVar.a("getShopping", new n(oVar))).booleanValue() ? 1 : 0;
        this.topStories = 1;
    }

    @Override // of0.b
    public String getName() {
        return "myself_discover";
    }
}
