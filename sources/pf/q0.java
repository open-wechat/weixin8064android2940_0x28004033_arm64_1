package pf;

import com.google.protobuf.t4;
import com.google.protobuf.y6;
import java.io.IOException;

/* loaded from: classes14.dex */
public class q0 extends com.google.protobuf.g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(com.google.protobuf.d0 d0Var, t4 t4Var) throws y6 {
        r0 r0VarNewBuilder = s0.newBuilder();
        try {
            r0VarNewBuilder.mergeFrom(d0Var, t4Var);
            return r0VarNewBuilder.buildPartial();
        } catch (y6 e16) {
            e16.f27355d = r0VarNewBuilder.buildPartial();
            throw e16;
        } catch (IOException e17) {
            y6 y6Var = new y6(e17.getMessage());
            y6Var.f27355d = r0VarNewBuilder.buildPartial();
            throw y6Var;
        }
    }
}
