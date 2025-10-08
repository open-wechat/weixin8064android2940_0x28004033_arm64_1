package pf;

import com.google.protobuf.t4;
import com.google.protobuf.y6;
import java.io.IOException;

/* loaded from: classes14.dex */
public class l0 extends com.google.protobuf.g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws y6 {
        m0 m0VarNewBuilder = n0.newBuilder();
        try {
            m0VarNewBuilder.mergeFrom(d0Var, t4Var);
            return m0VarNewBuilder.buildPartial();
        } catch (y6 e16) {
            e16.f27355d = m0VarNewBuilder.buildPartial();
            throw e16;
        } catch (IOException e17) {
            y6 y6Var = new y6(e17.getMessage());
            y6Var.f27355d = m0VarNewBuilder.buildPartial();
            throw y6Var;
        }
    }
}
