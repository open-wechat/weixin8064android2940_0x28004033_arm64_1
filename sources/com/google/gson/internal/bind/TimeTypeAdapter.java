package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.q;
import com.google.gson.r;
import com.google.gson.s;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes11.dex */
public final class TimeTypeAdapter extends r {

    /* renamed from: b, reason: collision with root package name */
    public static final s f26365b = new s() { // from class: com.google.gson.internal.bind.TimeTypeAdapter.1
        @Override // com.google.gson.s
        public r a(i iVar, ya.a aVar) {
            if (aVar.f433343a == Time.class) {
                return new TimeTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final DateFormat f26366a = new SimpleDateFormat("hh:mm:ss a");

    @Override // com.google.gson.r
    public Object b(za.b bVar) {
        synchronized (this) {
            if (bVar.I() == za.c.NULL) {
                bVar.C();
                return null;
            }
            try {
                return new Time(this.f26366a.parse(bVar.E()).getTime());
            } catch (ParseException e16) {
                throw new q(e16);
            }
        }
    }

    @Override // com.google.gson.r
    public void c(za.d dVar, Object obj) {
        Time time = (Time) obj;
        synchronized (this) {
            dVar.A(time == null ? null : this.f26366a.format((Date) time));
        }
    }
}
