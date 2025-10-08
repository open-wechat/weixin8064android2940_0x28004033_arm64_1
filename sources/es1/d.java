package es1;

import android.net.Uri;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gl.d4;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import vj.y6;
import wk5.t;

/* loaded from: classes14.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public static final JSONObject a(d dVar, y6 y6Var) throws JSONException {
        dVar.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", WxaLiteAppInfo.KEY_PAGE);
        jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, y6Var.a());
        d dVar2 = k.f223614i;
        jSONObject.put(d4.COL_ID, dVar2.d(y6Var));
        jSONObject.put("description", y6Var.d());
        jSONObject.put("webSocketDebuggerUrl", "ws://" + dVar2.d(y6Var));
        return jSONObject;
    }

    public static final fs1.h b(d dVar, fs1.h hVar, fs1.c cVar) throws IOException {
        dVar.getClass();
        hVar.f233012a.clear();
        ArrayList arrayList = hVar.f233013b;
        arrayList.clear();
        hVar.f233014c = null;
        String strA = cVar.a();
        if (strA == null) {
            throw new IOException("reader:" + cVar + " can not readLine");
        }
        String[] strArr = (String[]) new t(" ").e(strA, 3).toArray(new String[0]);
        if (strArr.length != 3) {
            throw new IOException("Invalid request line: ".concat(strA));
        }
        String str = strArr[0];
        hVar.f233014c = Uri.parse(strArr[1]);
        String str2 = strArr[2];
        while (true) {
            String strA2 = cVar.a();
            if (strA2 == null) {
                throw new EOFException();
            }
            if (kotlin.jvm.internal.o.b("", strA2)) {
                return hVar;
            }
            String[] strArr2 = (String[]) new t(": ").e(strA2, 2).toArray(new String[0]);
            if (strArr2.length != 2) {
                throw new IOException("Malformed header: ".concat(strA2));
            }
            String str3 = strArr2[0];
            String str4 = strArr2[1];
            hVar.f233012a.add(str3);
            arrayList.add(str4);
        }
    }

    public static final void c(d dVar, fs1.i iVar, fs1.d dVar2, OutputStream outputStream) {
        dVar.getClass();
        fs1.f fVar = iVar.f233017e;
        if (fVar != null) {
            iVar.a("Content-Type", ((fs1.e) fVar).f233010a);
            iVar.a("Content-Length", String.valueOf(((fs1.e) iVar.f233017e).f233011b.length));
        }
        dVar.e(iVar, dVar2);
        fs1.f fVar2 = iVar.f233017e;
        if (fVar2 != null) {
            outputStream.write(((fs1.e) fVar2).f233011b);
        }
    }

    public final String d(y6 y6Var) {
        return "/page/" + y6Var.name();
    }

    public final void e(fs1.i response, fs1.d writer) throws IOException {
        BufferedOutputStream bufferedOutputStream;
        kotlin.jvm.internal.o.g(response, "response");
        kotlin.jvm.internal.o.g(writer, "writer");
        String str = "HTTP/1.1 " + response.f233015c + ' ' + response.f233016d;
        int length = str.length();
        int i16 = 0;
        while (true) {
            bufferedOutputStream = writer.f233009a;
            if (i16 >= length) {
                break;
            }
            bufferedOutputStream.write(str.charAt(i16));
            i16++;
        }
        bufferedOutputStream.write(fs1.d.f233008b);
        ArrayList arrayList = response.f233012a;
        int size = arrayList.size();
        for (int i17 = 0; i17 < size; i17++) {
            String str2 = ((String) arrayList.get(i17)) + ": " + ((String) response.f233013b.get(i17));
            int length2 = str2.length();
            for (int i18 = 0; i18 < length2; i18++) {
                bufferedOutputStream.write(str2.charAt(i18));
            }
            bufferedOutputStream.write(fs1.d.f233008b);
        }
        bufferedOutputStream.write(fs1.d.f233008b);
        bufferedOutputStream.flush();
    }
}
