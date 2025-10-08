package com.tencent.mm.plugin.music.model.cache.ipc;

import android.content.ContentValues;
import android.text.TextUtils;
import ca3.t;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import da3.o2;
import iv0.r;
import iv0.v;

/* loaded from: classes6.dex */
public abstract class o {
    public static String a(String str) {
        r rVarP = t.l().p();
        if (rVarP != null && str.equalsIgnoreCase(rVarP.f272608e)) {
            return pa3.c.a(rVarP);
        }
        StringBuilder sb6 = new StringBuilder("0_");
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(str.getBytes()));
        return sb6.toString();
    }

    public static v b(String str) {
        ia3.c cVarX0 = o2.fa().x0(str);
        if (cVarX0 == null) {
            m2.e("MicroMsg.Music.MusicDataSourceMainProcessImp", "initData pMusic is null!'", null);
            return null;
        }
        v vVar = new v();
        vVar.f272630a = cVarX0.field_musicId;
        vVar.f272631b = cVarX0.field_musicUrl;
        vVar.f272632c = cVarX0.field_fileName;
        vVar.f272634e = cVarX0.field_fileCacheComplete;
        vVar.f272635f = cVarX0.field_pieceFileMIMEType;
        vVar.f272633d = cVarX0.field_indexBitData;
        vVar.f272636g = cVarX0.field_removeDirtyBit;
        return vVar;
    }

    public static void c(String str, String str2) {
        ia3.c cVarX0 = o2.fa().x0(str);
        if (cVarX0 == null) {
            m2.e("MicroMsg.Music.MusicDataSourceMainProcessImp", "setMusicMIMETypeByMusicId pMusic is null!'", null);
            return;
        }
        if (!TextUtils.isEmpty(cVarX0.field_pieceFileMIMEType) && cVarX0.field_pieceFileMIMEType.equals(str2)) {
            m2.e("MicroMsg.Music.MusicDataSourceMainProcessImp", "don't need update the piece file mime type", null);
            return;
        }
        m2.j("MicroMsg.Music.MusicDataSourceMainProcessImp", "updatePieceFileMIMEType()", null);
        ia3.d dVarFa = o2.fa();
        dVarFa.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("pieceFileMIMEType", str2);
        m2.j("MicroMsg.Music.PieceMusicInfoStorage", "updatePieceFileMIMEType raw=%d musicId=%s", Integer.valueOf(dVarFa.f268932e.e("PieceMusicInfo", contentValues, "musicId=?", new String[]{str})), str);
        ia3.c cVar = (ia3.c) ((on0.f) dVarFa.f268931d).get(str);
        if (cVar != null) {
            cVar.field_pieceFileMIMEType = str2;
        }
    }

    public static void d(String str, int i16) {
        ia3.d dVarFa = o2.fa();
        dVarFa.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("fileCacheComplete", Integer.valueOf(i16));
        if (i16 == 1) {
            contentValues.put("removeDirtyBit", (Integer) 1);
        }
        m2.j("MicroMsg.Music.PieceMusicInfoStorage", "updateMusicFileCacheComplete raw=%d musicId=%s fileCacheComplete=%d", Integer.valueOf(dVarFa.f268932e.e("PieceMusicInfo", contentValues, "musicId=?", new String[]{str})), str, Integer.valueOf(i16));
        ia3.c cVar = (ia3.c) ((on0.f) dVarFa.f268931d).get(str);
        if (cVar != null) {
            cVar.field_fileCacheComplete = i16;
            if (i16 == 1) {
                cVar.field_removeDirtyBit = 1;
            }
        }
    }

    public static void e(String str, byte[] bArr) {
        ia3.d dVarFa = o2.fa();
        dVarFa.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("indexBitData", bArr);
        int iE = dVarFa.f268932e.e("PieceMusicInfo", contentValues, "musicId=?", new String[]{str});
        if (iE <= 0) {
            m2.j("MicroMsg.Music.PieceMusicInfoStorage", "updateMusicFileIndexBitCache raw=%d musicId=%s", Integer.valueOf(iE), str);
        }
        ia3.c cVar = (ia3.c) ((on0.f) dVarFa.f268931d).get(str);
        if (cVar != null) {
            cVar.field_indexBitData = bArr;
        }
    }

    public static String f(String str) {
        ia3.c cVarX0;
        boolean z16;
        ia3.d dVarFa = o2.fa();
        dVarFa.getClass();
        if (TextUtils.isEmpty(str)) {
            m2.j("MicroMsg.Music.PieceMusicInfoStorage", "updatePieceMusicByUrl url is empty!", null);
            cVarX0 = null;
        } else {
            String strB = pa3.c.b(str);
            cVarX0 = dVarFa.x0(strB);
            if (cVarX0 == null) {
                cVarX0 = new ia3.c();
                z16 = false;
            } else {
                z16 = true;
            }
            cVarX0.field_musicId = strB;
            cVarX0.field_musicUrl = str;
            String strD = pa3.c.d(str);
            cVarX0.field_fileName = strD;
            m2.j("MicroMsg.Music.PieceMusicInfoStorage", "updatePieceMusicByUrl musicId:%s, field_fileName:%s", strB, strD);
            if (z16) {
                m2.j("MicroMsg.Music.PieceMusicInfoStorage", "update PieceMusicInfo", null);
                dVarFa.update(cVarX0, new String[0]);
            } else {
                m2.j("MicroMsg.Music.PieceMusicInfoStorage", "insert PieceMusicInfo", null);
                dVarFa.insert(cVarX0);
            }
            ((on0.f) dVarFa.f268931d).put(strB, cVarX0);
        }
        if (cVarX0 != null) {
            return cVarX0.field_musicId;
        }
        return null;
    }
}
