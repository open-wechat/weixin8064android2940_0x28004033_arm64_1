package com.tencent.kinda.framework.app;

import com.tencent.kinda.gen.KFileService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

/* loaded from: classes6.dex */
public class KindaFileServiceImpl implements KFileService {
    @Override // com.tencent.kinda.gen.KFileService
    public byte[] getData(String str) throws IOException {
        byte[] bArr = new byte[0];
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a3.f181960a.getAssets().open("kinda-strings/" + str), StandardCharsets.UTF_8));
            StringBuilder sb6 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return sb6.toString().getBytes();
                }
                sb6.append(line);
            }
        } catch (IOException e16) {
            m2.e("kinda KindaFileServiceImpl", "kinda\u6253\u5f00json\u8d44\u6e90\u6587\u4ef6\u65f6\u51fa\u9519\uff0c\u9519\u8bef\u4fe1\u606f\u662f\uff1a" + e16.getMessage(), null);
            return bArr;
        }
    }
}
