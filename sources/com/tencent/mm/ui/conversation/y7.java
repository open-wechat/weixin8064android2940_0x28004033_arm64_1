package com.tencent.mm.ui.conversation;

import android.database.AbstractCursor;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class y7 extends AbstractCursor {

    /* renamed from: f, reason: collision with root package name */
    public Cursor f195323f;

    /* renamed from: g, reason: collision with root package name */
    public final t7[] f195324g;

    /* renamed from: h, reason: collision with root package name */
    public final int f195325h;

    /* renamed from: d, reason: collision with root package name */
    public final DataSetObserver f195321d = new r7(this);

    /* renamed from: e, reason: collision with root package name */
    public int f195322e = -1;

    /* renamed from: i, reason: collision with root package name */
    public final int f195326i = 100;

    /* renamed from: m, reason: collision with root package name */
    public int f195327m = -1;

    /* renamed from: n, reason: collision with root package name */
    public LinkedList f195328n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final u7 f195329o = new u7();

    public y7(x7 x7Var, t7... t7VarArr) {
        this.f195325h = 1;
        this.f195325h = x7Var.f195296d;
        if (t7VarArr.length < 2) {
            this.f195324g = t7VarArr;
        } else {
            this.f195324g = new t7[]{t7VarArr[0], t7VarArr[1]};
        }
        this.f195323f = this.f195324g[0].d();
        for (int i16 = 0; i16 < this.f195324g.length; i16++) {
            if (i(i16) != null) {
                i(i16).registerDataSetObserver(this.f195321d);
            }
        }
    }

    public static /* synthetic */ int a(y7 y7Var, int i16) {
        ((AbstractCursor) y7Var).mPos = i16;
        return i16;
    }

    public static /* synthetic */ int b(y7 y7Var, int i16) {
        ((AbstractCursor) y7Var).mPos = i16;
        return i16;
    }

    public void c() {
        if (this.f195327m != -1) {
            this.f195329o.f195239c++;
        }
        this.f195327m = -1;
        this.f195328n = new LinkedList();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int length = this.f195324g.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i(i16) != null) {
                i(i16).close();
            }
        }
        super.close();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void deactivate() {
        int length = this.f195324g.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i(i16) != null) {
                i(i16).deactivate();
            }
        }
        super.deactivate();
    }

    public final Cursor f() {
        Cursor cursor = this.f195323f;
        if (cursor == null || cursor.isClosed()) {
            onMove(-1, this.f195322e);
        }
        return this.f195323f;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public byte[] getBlob(int i16) {
        return f().getBlob(i16);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.f195323f != null ? f().getColumnNames() : new String[0];
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        int length = this.f195324g.length;
        int count = 0;
        for (int i16 = 0; i16 < length; i16++) {
            if (i(i16) != null) {
                count += i(i16).getCount();
            }
        }
        return count;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public double getDouble(int i16) {
        return f().getDouble(i16);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public float getFloat(int i16) {
        return f().getFloat(i16);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getInt(int i16) {
        return f().getInt(i16);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public long getLong(int i16) {
        return f().getLong(i16);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public short getShort(int i16) {
        return f().getShort(i16);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public String getString(int i16) {
        return f().getString(i16);
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public int getType(int i16) {
        return f().getType(i16);
    }

    public final Cursor i(int i16) {
        return this.f195324g[i16].d();
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public boolean isNull(int i16) {
        return f().isNull(i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.database.AbstractCursor, android.database.CrossProcessCursor
    public boolean onMove(int i16, int i17) {
        int i18;
        int i19;
        v7 v7Var;
        u7 u7Var = this.f195329o;
        u7Var.f195237a++;
        this.f195322e = i17;
        t7[] t7VarArr = this.f195324g;
        if (t7VarArr.length < 2) {
            try {
                u7Var.f195238b++;
                Cursor cursorD = t7VarArr[0].d();
                this.f195323f = cursorD;
                return cursorD.moveToPosition(i17);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.s("MergeSortCursorWrapper", "onMoveOneCursorOnly fail:" + th6.getMessage(), null);
                return false;
            }
        }
        int i26 = this.f195327m;
        int size = this.f195328n.size() + i26;
        if (i26 > i17 || i17 >= size) {
            u7Var.f195240d++;
            t7 t7Var = t7VarArr[0];
            int i27 = 1;
            t7 t7Var2 = t7VarArr[1];
            int i28 = this.f195326i;
            if (i17 > 0) {
                i28 *= ((i28 - 1) + i17) / i28;
            }
            int i29 = i28 * 2;
            int iMin = Math.min(i29, getCount());
            if (iMin < i29) {
                i28 = iMin;
            }
            w7 w7VarB = t7Var.b(0);
            w7 w7VarB2 = t7Var2.b(0);
            LinkedList linkedList = new LinkedList();
            int i36 = 0;
            int i37 = 0;
            int i38 = 0;
            while (i38 < i28) {
                w7 w7Var = w7.f195272f;
                if (w7Var == w7VarB && w7Var == w7VarB2) {
                    break;
                }
                if (w7Var == w7VarB) {
                    linkedList.add(new v7(i27, i36, w7VarB2));
                    i36++;
                    w7VarB2 = t7Var2.b(i36);
                } else if (w7Var == w7VarB2) {
                    linkedList.add(new v7(0, i37, w7VarB));
                    i37++;
                    w7VarB = t7Var.b(i37);
                } else {
                    u7Var.f195241e++;
                    if (this.f195325h * w7VarB.compareTo(w7VarB2) <= 0) {
                        linkedList.add(new v7(0, i37, w7VarB));
                        i37++;
                        w7VarB = t7Var.b(i37);
                        i19 = 1;
                    } else {
                        i19 = 1;
                        linkedList.add(new v7(1, i36, w7VarB2));
                        i36++;
                        w7VarB2 = t7Var2.b(i36);
                    }
                    i38++;
                    i27 = i19;
                }
                i19 = 1;
                i38++;
                i27 = i19;
            }
            if (linkedList.size() != i28) {
                i18 = 0;
                com.tencent.mm.sdk.platformtools.m2.s("MergeSortCursorWrapper", "fillWindow K=%d, N=%d (%d), iterator=[%d, %d]", 0, Integer.valueOf(linkedList.size()), Integer.valueOf(i28), Integer.valueOf(i37), Integer.valueOf(i36));
            } else {
                i18 = 0;
            }
            this.f195327m = i18;
            this.f195328n = linkedList;
        } else {
            u7Var.f195238b++;
            i18 = 0;
        }
        try {
            v7Var = (v7) this.f195328n.get(i17 - this.f195327m);
        } catch (IndexOutOfBoundsException e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MergeSortCursorWrapper", "locateElement fail:" + e16.getMessage(), null);
            v7Var = null;
        }
        if (v7Var != null) {
            try {
                Cursor cursorD2 = t7VarArr[v7Var.f195256a].d();
                this.f195323f = cursorD2;
                return cursorD2.moveToPosition(v7Var.f195257b);
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.s("MergeSortCursorWrapper", "onMoveTwoCursorMixed fail:" + th7.getMessage(), null);
            }
        }
        return i18;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void registerContentObserver(ContentObserver contentObserver) {
        int length = this.f195324g.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i(i16) != null) {
                i(i16).registerContentObserver(contentObserver);
            }
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        int length = this.f195324g.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i(i16) != null) {
                i(i16).registerDataSetObserver(dataSetObserver);
            }
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public boolean requery() {
        int length = this.f195324g.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i(i16) != null && !i(i16).requery()) {
                return false;
            }
        }
        return true;
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void unregisterContentObserver(ContentObserver contentObserver) {
        int length = this.f195324g.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i(i16) != null) {
                i(i16).unregisterContentObserver(contentObserver);
            }
        }
    }

    @Override // android.database.AbstractCursor, android.database.Cursor
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        int length = this.f195324g.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (i(i16) != null) {
                i(i16).unregisterDataSetObserver(dataSetObserver);
            }
        }
    }
}
