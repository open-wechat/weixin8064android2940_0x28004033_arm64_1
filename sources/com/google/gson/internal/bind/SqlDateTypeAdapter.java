package com.google.gson.internal.bind;

import com.google.gson.i;
import com.google.gson.q;
import com.google.gson.r;
import com.google.gson.s;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* loaded from: classes11.dex */
public final class SqlDateTypeAdapter extends r {

    /* renamed from: b, reason: collision with root package name */
    public static final s f26363b = new s() { // from class: com.google.gson.internal.bind.SqlDateTypeAdapter.1
        @Override // com.google.gson.s
        public r a(i iVar, ya.a aVar) {
            if (aVar.f433343a == Date.class) {
                return new SqlDateTypeAdapter();
            }
            return null;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final DateFormat f26364a = new SimpleDateFormat("MMM d, yyyy");

    @Override // com.google.gson.r
    public Object b(za.b bVar) {
        synchronized (this) {
            if (bVar.I() == za.c.NULL) {
                bVar.C();
                return null;
            }
            try {
                return new Date(this.f26364a.parse(bVar.E()).getTime());
            } catch (ParseException e16) {
                throw new q(e16);
            }
        }
    }

    @Override // com.google.gson.r
    public void c(za.d dVar, Object obj) {
        Date date = (Date) obj;
        synchronized (this) {
            dVar.A(date == null ? null : this.f26364a.format((java.util.Date) date));
        }
    }
}
