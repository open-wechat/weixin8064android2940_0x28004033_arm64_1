package dz0;

import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public final class g6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w6 f217192d;

    public g6(w6 w6Var) {
        this.f217192d = w6Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        w6 w6Var = this.f217192d;
        if (jCurrentTimeMillis - w6Var.f217475p1 <= 86400000) {
            return;
        }
        w6Var.f217475p1 = System.currentTimeMillis();
        Cursor cursorJ = w6Var.yc().f120535d.j("select count(*) from FinderContact", null);
        try {
            cursorJ.moveToFirst();
            long j16 = cursorJ.getLong(0);
            String name = Thread.currentThread().getName();
            kotlin.jvm.internal.o.f(name, "getName(...)");
            new t32.r("FinderContactStorage.reportSize", wk5.i0.s("select count(*) from FinderContact", ',', ';', false, 4, null), 0L, name, j16).a();
            ai5.b.a(cursorJ, null);
            cursorJ = w6Var.Xd().f120435d.j("select count(*) from FinderMsgAliasContactStorage", null);
            try {
                cursorJ.moveToFirst();
                long j17 = cursorJ.getLong(0);
                String name2 = Thread.currentThread().getName();
                kotlin.jvm.internal.o.f(name2, "getName(...)");
                new t32.r("FinderMsgAliasContactStorage.reportSize", wk5.i0.s("select count(*) from FinderMsgAliasContactStorage", ',', ';', false, 4, null), 0L, name2, j17).a();
                ai5.b.a(cursorJ, null);
                cursorJ = w6Var.pe().f120339d.j("select count(*) from FinderSessionInfo", null);
                try {
                    cursorJ.moveToFirst();
                    long j18 = cursorJ.getLong(0);
                    String name3 = Thread.currentThread().getName();
                    kotlin.jvm.internal.o.f(name3, "getName(...)");
                    new t32.r("FinderSessionInfoStorage.reportSize", wk5.i0.s("select count(*) from FinderSessionInfo", ',', ';', false, 4, null), 0L, name3, j18).a();
                    ai5.b.a(cursorJ, null);
                    cursorJ = w6Var.Zd().f120487d.j("select count(*) from FinderMsgContactStorage", null);
                    try {
                        cursorJ.moveToFirst();
                        long j19 = cursorJ.getLong(0);
                        String name4 = Thread.currentThread().getName();
                        kotlin.jvm.internal.o.f(name4, "getName(...)");
                        new t32.r("FinderMsgStrangerContactStorage.reportSize", wk5.i0.s("select count(*) from FinderMsgContactStorage", ',', ';', false, 4, null), 0L, name4, j19).a();
                        ai5.b.a(cursorJ, null);
                        cursorJ = w6Var.Jc().f119331d.j("select count(*) from FinderConversation", null);
                        try {
                            cursorJ.moveToFirst();
                            long j26 = cursorJ.getLong(0);
                            String name5 = Thread.currentThread().getName();
                            kotlin.jvm.internal.o.f(name5, "getName(...)");
                            new t32.r("FinderConversationStorage.reportSize", wk5.i0.s("select count(*) from FinderConversation", ',', ';', false, 4, null), 0L, name5, j26).a();
                            ai5.b.a(cursorJ, null);
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
