package da5;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.orm.Binding;
import com.tencent.wcdb.orm.Field;
import com.tencent.wcdb.orm.TableBinding;
import com.tencent.wcdb.winq.ColumnConstraint;
import com.tencent.wcdb.winq.ColumnDef;
import com.tencent.wcdb.winq.ColumnType;
import com.tencent.wcdb.winq.StatementCreateIndex;
import gl.d4;

/* loaded from: classes10.dex */
public class e implements TableBinding {

    /* renamed from: a, reason: collision with root package name */
    public static final Binding f209610a;

    /* renamed from: b, reason: collision with root package name */
    public static final e f209611b;

    /* renamed from: c, reason: collision with root package name */
    public static final Field f209612c;

    /* renamed from: d, reason: collision with root package name */
    public static final Field f209613d;

    /* renamed from: e, reason: collision with root package name */
    public static final Field f209614e;

    /* renamed from: f, reason: collision with root package name */
    public static final Field f209615f;

    /* renamed from: g, reason: collision with root package name */
    public static final Field f209616g;

    static {
        Binding binding = new Binding();
        f209610a = binding;
        e eVar = new e();
        f209611b = eVar;
        Field field = new Field(d4.COL_LOCALID, eVar, 1, false, false);
        f209612c = field;
        ColumnType columnType = ColumnType.Integer;
        binding.addColumnDef(new ColumnDef(field, columnType));
        binding.addIndex("FavModInfo_LocalId_Index", true, new StatementCreateIndex().ifNotExist().indexedBy(field));
        Field field2 = new Field("modItem", eVar, 2, false, false);
        f209613d = field2;
        binding.addColumnDef(new ColumnDef(field2, ColumnType.BLOB));
        Field field3 = new Field("time", eVar, 3, false, false);
        f209614e = field3;
        binding.addColumnDef(new ColumnDef(field3, columnType));
        Field field4 = new Field("type", eVar, 4, false, false);
        f209615f = field4;
        binding.addColumnDef(new ColumnDef(field4, columnType));
        Field field5 = new Field(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, eVar, 5, false, false);
        f209616g = field5;
        ColumnDef columnDef = new ColumnDef(field5, columnType);
        columnDef.constraint(new ColumnConstraint().defaultTo(1));
        binding.addColumnDef(columnDef);
        binding.addIndex("IndexLocalId_Type", true, new StatementCreateIndex().ifNotExist().indexedBy(field, field4));
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Field[] allBindingFields() {
        return new Field[]{f209612c, f209613d, f209614e, f209615f, f209616g};
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Binding baseBinding() {
        return f209610a;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public void bindField(Object obj, Field field, int i16, PreparedStatement preparedStatement) {
        p pVar = (p) obj;
        int fieldId = field.getFieldId();
        if (fieldId == 1) {
            preparedStatement.bindInteger(pVar.f209701a, i16);
            return;
        }
        if (fieldId == 2) {
            byte[] bArr = pVar.f209702b;
            if (bArr != null) {
                preparedStatement.bindBLOB(bArr, i16);
                return;
            } else {
                preparedStatement.bindNull(i16);
                return;
            }
        }
        if (fieldId == 3) {
            preparedStatement.bindInteger(pVar.f209703c, i16);
        } else if (fieldId == 4) {
            preparedStatement.bindInteger(pVar.f209704d, i16);
        } else {
            if (fieldId != 5) {
                return;
            }
            preparedStatement.bindInteger(pVar.f209705e, i16);
        }
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Class bindingType() {
        return p.class;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public Object extractObject(Field[] fieldArr, PreparedStatement preparedStatement, Class cls) {
        p pVar = (p) cls.newInstance();
        int i16 = 0;
        for (Field field : fieldArr) {
            int fieldId = field.getFieldId();
            if (fieldId == 1) {
                pVar.f209701a = preparedStatement.getLong(i16);
            } else if (fieldId != 2) {
                if (fieldId == 3) {
                    pVar.f209703c = preparedStatement.getLong(i16);
                } else if (fieldId == 4) {
                    pVar.f209704d = preparedStatement.getInt(i16);
                } else if (fieldId == 5) {
                    pVar.f209705e = preparedStatement.getInt(i16);
                }
            } else if (preparedStatement.getColumnType(i16) != ColumnType.Null) {
                pVar.f209702b = preparedStatement.getBLOB(i16);
            }
            i16++;
        }
        return pVar;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ boolean isAutoIncrement(Object obj) {
        return false;
    }

    @Override // com.tencent.wcdb.orm.TableBinding
    public /* bridge */ /* synthetic */ void setLastInsertRowId(Object obj, long j16) {
    }
}
