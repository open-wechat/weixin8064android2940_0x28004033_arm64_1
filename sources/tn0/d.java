package tn0;

import dm.g;
import java.util.Map;
import rn0.h;
import rn0.q;

/* loaded from: classes7.dex */
public final class d extends h {

    /* renamed from: b, reason: collision with root package name */
    public String f365973b;

    /* renamed from: c, reason: collision with root package name */
    public String f365974c;

    @Override // rn0.h
    public h a() {
        d dVar = new d();
        dVar.f365973b = this.f365973b;
        dVar.f365974c = this.f365974c;
        return dVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, g gVar, int i16, int i17) {
        if (this.f365973b == null || sb6 == null) {
            return;
        }
        sb6.append("<textannouncement>" + this.f365973b + "</textannouncement>");
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        this.f365973b = map != null ? (String) map.get(".msg.appmsg.textannouncement") : null;
        this.f365974c = map != null ? (String) map.get(".msg.appmsg.announcement") : null;
        if (map != null) {
        }
    }
}
