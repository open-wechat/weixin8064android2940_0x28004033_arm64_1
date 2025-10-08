package com.tencent.kinda.framework.app;

import android.database.Cursor;
import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public class KindaCacheStg extends l0 {
    public static final String[] SQL_CREATE = {l0.getCreateSQLs(KindaCacheItem.info, "KindaCacheTable")};
    public static final String TABLE_NAME = "KindaCacheTable";
    public static final String TAG = "MicroMsg.KindaCacheStg";

    /* renamed from: db, reason: collision with root package name */
    private i0 f27481db;

    public KindaCacheStg(i0 i0Var) {
        super(i0Var, KindaCacheItem.info, "KindaCacheTable", null);
        this.f27481db = i0Var;
    }

    public KindaCacheItem get(String str) {
        Cursor cursorJ = this.f27481db.j("select * from KindaCacheTable where key=?", new String[]{str});
        if (cursorJ == null) {
            return null;
        }
        if (cursorJ.getCount() == 0) {
            cursorJ.close();
            return null;
        }
        cursorJ.moveToFirst();
        KindaCacheItem kindaCacheItem = new KindaCacheItem();
        kindaCacheItem.convertFrom(cursorJ);
        cursorJ.close();
        return kindaCacheItem;
    }

    public void save(KindaCacheItem kindaCacheItem) {
        super.replace(kindaCacheItem);
    }
}
