package com.tencent.mm.pluginsdk.model;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class e2 extends AsyncTask {

    /* renamed from: a */
    public final /* synthetic */ Context f178999a;

    /* renamed from: b */
    public final /* synthetic */ String[] f179000b;

    /* renamed from: c */
    public final /* synthetic */ s70.e f179001c;

    public e2(Context context, String[] strArr, s70.e eVar) {
        this.f178999a = context;
        this.f179000b = strArr;
        this.f179001c = eVar;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        return this.f178999a.getContentResolver().query(Uri.parse(f2.f179009a), null, null, this.f179000b, null);
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        Cursor cursor = (Cursor) obj;
        s70.e eVar = this.f179001c;
        if (cursor == null || cursor.getCount() <= 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : this.f179000b) {
                arrayList.add(new d3(-1, str, "", "", "", 10237));
            }
            eVar.e3(arrayList);
        } else {
            cursor.moveToFirst();
            ArrayList arrayList2 = new ArrayList();
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                arrayList2.add(new d3(cursor.getInt(cursor.getColumnIndex("_id")), cursor.getString(cursor.getColumnIndex("product_id")), cursor.getString(cursor.getColumnIndex("full_price")), cursor.getString(cursor.getColumnIndex("price_currency")), cursor.getString(cursor.getColumnIndex("price_amount")), cursor.getInt(cursor.getColumnIndex("product_state"))));
                cursor.moveToNext();
            }
            cursor.close();
            eVar.e3(arrayList2);
        }
        super.onPostExecute(cursor);
    }
}
